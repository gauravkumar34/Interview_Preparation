# Payment System — LLD Interview Q&A

> Complete question bank based on the Payment System built from scratch in Java.
> Covers domain design, concurrency, thread safety, idempotency, retries, and event handling.

---

## Table of Contents

1. [Domain Model Questions](#1-domain-model-questions)
2. [Concurrency & Thread Safety](#2-concurrency--thread-safety)
3. [Idempotency](#3-idempotency)
4. [Retry & Resilience](#4-retry--resilience)
5. [Event Handling & Async](#5-event-handling--async)
6. [PaymentService Orchestration](#6-paymentservice-orchestration)
7. [Design Patterns Used](#7-design-patterns-used)
8. [Failure Scenarios](#8-failure-scenarios)
9. [Rapid Fire — One-Liners](#9-rapid-fire--one-liners)
10. [System Design Extensions](#10-system-design-extensions)

---

## 1. Domain Model Questions

---

**Q: Why did you use `BigDecimal` for the `Money` class instead of `double` or `float`?**

`double` and `float` are IEEE 754 floating-point — they cannot represent all decimal fractions exactly.
`0.1 + 0.2` in Java gives `0.30000000000000004`. For financial calculations that is unacceptable.
`BigDecimal` does exact decimal arithmetic. It is the industry standard for any money-related field.

```java
// WRONG — never do this with money
double a = 0.1 + 0.2;  // 0.30000000000000004

// CORRECT
BigDecimal a = new BigDecimal("0.1").add(new BigDecimal("0.2")); // 0.3 exactly
```

---

**Q: Why is `Money` immutable? What does that give you?**

Immutability means once a `Money` object is created, its fields never change.
Benefits in a payment system:

- **Thread safety for free** — immutable objects can be shared across threads with zero synchronization overhead.
- **No accidental mutation** — a service layer cannot quietly change the amount mid-flight.
- **Predictable equals/hashCode** — safe to use as map keys or in sets.

Enforced by: `final` fields, no setters, and `add()` returns a **new** `Money` object rather than modifying `this`.

---

**Q: Why store wallet balance in paise (integer) instead of rupees (decimal)?**

Integer arithmetic is always exact. Decimal arithmetic on `long` paise:

- `₹10.50` → stored as `1050L`
- No floating point ever touches the balance
- `AtomicLong` CAS operations work on `long` — there is no `AtomicBigDecimal` in Java

When displaying to the user, divide by 100. Internally, always operate as an integer.

---

**Q: What is the difference between an Entity and a Value Object? Give examples from this system.**

| Concept | Definition | Examples in this system |
|---|---|---|
| Entity | Has a unique identity. Two objects with same data are NOT equal if IDs differ. | `Payment`, `User`, `Wallet` |
| Value Object | Has no identity. Two objects with same data ARE equal. Immutable. | `Money`, `PaymentRequest` |

`Money.of(100, "INR")` and another `Money.of(100, "INR")` are equal — they represent the same value.
Two `Payment` objects with `paymentId = "abc"` and `paymentId = "xyz"` are different even if all other fields match.

---

**Q: Why does `Payment` have both `createdAt` and `updatedAt`?**

`createdAt` is immutable — set once at construction, never changes.
`updatedAt` changes on every state transition (`PENDING → PROCESSING → SUCCESS`).

This gives you a complete audit trail:
- How long was the payment in `PENDING` state? (`markProcessing.time - createdAt`)
- How long did the gateway call take? (`markSuccess.time - markProcessing.time`)
- Total end-to-end latency? (`updatedAt - createdAt` at final state)

---

**Q: Why is `PaymentStatus` a separate enum and not a String field?**

Three reasons:

1. **Compile-time safety** — `payment.setStatus("SUCESS")` compiles and silently creates an invalid state. An enum makes this impossible.
2. **Exhaustive switch** — the compiler forces you to handle all states in a `switch` expression.
3. **Behaviour per state** — enums can carry methods, making state-specific logic clean.

---

## 2. Concurrency & Thread Safety

---

**Q: Explain the race condition in wallet debit. What exactly goes wrong?**

This is a classic **check-then-act** race condition.

```
Initial balance: ₹1000

Thread A: reads balance = 1000 ✓ (1000 >= 800)
                                          Thread B: reads balance = 1000 ✓ (1000 >= 800)
Thread A: balance = 1000 - 800 = 200, writes 200
                                          Thread B: balance = 1000 - 800 = 200, writes 200
```

Result: ₹1600 was debited from a ₹1000 wallet. Thread B read a **stale** value. Both transactions succeed. The user gets free money.

This happens because `read → check → write` are **three separate CPU operations**, not one atomic unit. The OS can context-switch between any of them.

---

**Q: How does `AtomicLong.compareAndSet()` fix this? Explain the CAS loop.**

CAS = Compare And Swap. It is a single **atomic CPU instruction** (`CMPXCHG` on x86).

```java
public boolean debit(long amountPaise) {
    while (true) {
        long current = balanceInPaise.get();             // 1. read current value

        if (current < amountPaise) return false;         // 2. check against OUR snapshot

        // 3. "Only write if value is still what I read — atomically"
        if (balanceInPaise.compareAndSet(current, current - amountPaise)) {
            return true;                                 // 4. won the race
        }
        // 5. Another thread changed it — re-read and retry
    }
}
```

With the same scenario:

```
Thread A: CAS(1000, 200) — succeeds. Balance = 200.
Thread B: CAS(1000, 200) — FAILS. Balance is now 200, not 1000.
Thread B: re-reads 200. 200 >= 800? NO. Returns false. Correctly rejected.
```

No thread ever blocks. No lock. No deadlock possible. This is **lock-free concurrency**.

---

**Q: Why `volatile` on `Payment.status`? What problem does it solve?**

Modern CPUs have per-core caches (L1/L2). Without `volatile`:

- Thread A writes `status = SUCCESS` to its CPU cache
- Thread B reads `status` — but reads from **its own stale cache** — still sees `PROCESSING`

`volatile` forces:
- Every **write** goes directly to main memory
- Every **read** fetches directly from main memory, bypassing cache

All threads see the latest value immediately. Without it, you'd have payment notifications saying "success" while the status stored in another thread's view still shows "processing".

---

**Q: Why `synchronized` on `markSuccess()` and `markProcessing()` in `Payment`? Isn't `volatile` enough?**

`volatile` solves **visibility** — all threads see the latest value.
`synchronized` solves **atomicity** — the entire check-and-update block runs as one unit.

State transition logic is:

```java
public synchronized void markSuccess() {
    if (status != PaymentStatus.PROCESSING)      // check
        throw new IllegalStateException(...);
    this.status = PaymentStatus.SUCCESS;         // act
    this.updatedAt = Instant.now();
}
```

Without `synchronized`, two threads could both pass the `if` check before either writes. The lock on `this` (the `Payment` object) ensures only one thread executes the transition at a time.

Rule of thumb: **`volatile` for single-field visibility, `synchronized` for multi-step atomic operations.**

---

**Q: Why `ConcurrentHashMap` in the repositories? Why not `Collections.synchronizedMap(new HashMap())`?**

`synchronizedMap` wraps every operation in a single lock on the whole map. Under high concurrency, all threads queue up for that one lock — a bottleneck.

`ConcurrentHashMap`:
- Uses **segment-level locking** (Java 8+: lock-free reads via CAS, write locks per bucket)
- Reads are **entirely lock-free**
- Multiple threads can write to **different buckets simultaneously**
- Throughput scales with thread count

For a payment system handling 10,000 TPS, `synchronizedMap` would be the bottleneck. `ConcurrentHashMap` is the standard choice.

---

**Q: Why did you use a bounded `ThreadPoolExecutor` instead of `Executors.newFixedThreadPool()`?**

`Executors.newFixedThreadPool(N)` uses an **unbounded** `LinkedBlockingQueue` internally.

Under a traffic surge:
- 10,000 requests come in
- 50 threads process them
- 9,950 tasks queue up in memory
- Queue grows without bound → **OutOfMemoryError**

Our version:

```java
new ThreadPoolExecutor(
    20, 50,
    60L, TimeUnit.SECONDS,
    new LinkedBlockingQueue<>(1000),          // bounded — max 1000 queued
    new ThreadPoolExecutor.CallerRunsPolicy() // if full, HTTP thread processes the task
);
```

`CallerRunsPolicy` means: when the queue is full, the **calling thread** runs the task itself.
This naturally slows down the request acceptance rate — **backpressure**. The system degrades gracefully instead of crashing.

---

## 3. Idempotency

---

**Q: What is idempotency? Why is it critical in payments?**

An operation is idempotent if calling it multiple times with the same input produces the same result as calling it once, with no additional side effects.

In payments, network failures cause clients to retry requests. Without idempotency:

```
Client sends "charge ₹500"
→ Server charges ₹500, sends response
→ Network drops the response
→ Client retries "charge ₹500"
→ Server charges ₹500 AGAIN
→ Customer charged twice
```

With idempotency keys, the second request returns the original payment result — no second charge.

---

**Q: How is idempotency implemented in this system?**

1. Client generates a **UUID idempotency key** before sending the request
2. On every retry, client sends the **same key**
3. Server checks `PaymentRepository.findByIdempotencyKey(key)` before doing anything
4. If found — return the existing `Payment` immediately, no processing
5. If not found — create payment, **save it first** (owning the key), then process

```java
Optional<Payment> existing = repository.findByIdempotencyKey(request.getIdempotencyKey());
if (existing.isPresent()) {
    return existing.get(); // same result, zero side effects
}
// Only here if this is a genuinely new request
Payment payment = new Payment(request);
repository.save(payment); // claim this key before any processing
```

The key insight: save to DB **before** gateway call. This way if we crash mid-process, the next retry finds the existing record and can reconcile.

---

**Q: What happens if two concurrent threads arrive with the same idempotency key simultaneously?**

This is the **double-submit race condition**. Both threads:

1. Check for existing payment — both find nothing
2. Both create a new `Payment` object
3. Both try to save to the repository

The fix: the repository `save` on the idempotency key column uses a **unique database constraint**. The second write throws a constraint violation exception. The second thread catches it, re-queries, and returns the first payment.

In the in-memory mock, `ConcurrentHashMap.putIfAbsent()` handles this atomically.

---

## 4. Retry & Resilience

---

**Q: Explain exponential backoff. Why not retry immediately?**

Immediate retry is harmful. If the gateway is overloaded, hammering it with instant retries makes it worse.

Exponential backoff: each retry waits **twice as long** as the previous.

```java
long waitMs = 100; // 100ms → 200ms → 400ms
while (attempt < maxAttempts) {
    GatewayResponse response = gateway.process(payment);
    if (response.success()) return response;
    Thread.sleep(waitMs);
    waitMs *= 2; // double the wait
    attempt++;
}
```

Pattern: `100ms → 200ms → 400ms`. Gives the gateway time to recover. Standard practice: add **jitter** (random ±20%) in production to prevent **thundering herd** — all clients retrying at the exact same moment.

---

**Q: What is thundering herd and how do you prevent it?**

If 1,000 clients all fail at the same instant and retry with the same backoff intervals, they all retry at `T+100ms`, `T+200ms` etc. — simultaneously overwhelming the gateway again.

**Jitter** adds randomness:

```java
long jitter = (long)(waitMs * 0.2 * Math.random()); // ±20%
Thread.sleep(waitMs + jitter);
```

Now retries are spread across a window instead of synchronized spikes. Used by AWS, Google, and every major payment processor.

---

**Q: What is a Circuit Breaker and when would you add it here?**

A circuit breaker tracks gateway failure rate. If failures exceed a threshold (e.g., 50% in 10 seconds), it **opens** — all subsequent calls fail immediately without hitting the gateway.

Three states:
- **Closed** — normal, calls go through
- **Open** — gateway is down, fail fast, don't waste time
- **Half-open** — after a cooldown, allow one test request through; if it succeeds, close again

The retry logic alone doesn't protect against a gateway that is **completely down** — you'd exhaust all retries on every request. A circuit breaker prevents that. Libraries: Resilience4j, Hystrix.

---

## 5. Event Handling & Async

---

**Q: Why use a `BlockingQueue` for the event bus? What does "blocking" mean here?**

`BlockingQueue` is a thread-safe queue with two critical behaviours:

- **`put()` blocks** when the queue is full — the producer thread waits instead of crashing
- **`take()` blocks** when the queue is empty — the consumer thread waits instead of spinning (which wastes CPU)

This is the **producer-consumer pattern**. HTTP threads produce events. Worker threads consume them. The queue is the buffer between them.

```java
// Producer (HTTP thread) — waits up to 2s if queue is full
boolean accepted = eventQueue.offer(event, 2, TimeUnit.SECONDS);

// Consumer (worker thread) — waits up to 1s if queue is empty
PaymentEvent event = eventQueue.poll(1, TimeUnit.SECONDS);
```

Bounded size (5000) means if consumers fall behind, producers get backpressure — they slow down rather than running the system out of memory.

---

**Q: Why is notification sent asynchronously? What if it fails?**

Notifications (SMS, email, push) can take 200ms–2s. The payment itself might take only 50ms. Making the user wait for notification delivery is a poor user experience and bad system design.

```java
CompletableFuture
    .runAsync(() -> notifier.notify(userId, message), notificationExecutor)
    .exceptionally(ex -> {
        // Log but do NOT fail the payment
        System.err.println("Notification failed: " + ex.getMessage());
        return null;
    });
```

The payment is **already SUCCESS** before notification is sent. Notification failure is a separate concern — it gets retried by a dedicated notification service, not by rolling back the payment.

---

**Q: What is `CompletableFuture` and how does it differ from a plain `Future`?**

| Feature | `Future` | `CompletableFuture` |
|---|---|---|
| Get result | `future.get()` — blocks | `thenApply()` — non-blocking callback |
| Chain operations | Not possible | `thenApply → thenAccept → thenRun` |
| Exception handling | `try/catch` on `get()` | `.exceptionally()` — clean handling |
| Run async | Via `ExecutorService.submit()` | `CompletableFuture.runAsync()` |

`CompletableFuture` lets you build async pipelines without blocking threads. In the notification case: fire-and-forget with error handling in one clean chain.

---

## 6. PaymentService Orchestration

---

**Q: Walk me through the complete flow of `initiatePayment()` step by step.**

```
1. IDEMPOTENCY CHECK
   → findByIdempotencyKey(request.key)
   → If found: return existing payment immediately (no side effects)

2. CREATE PAYMENT
   → new Payment(request) — status = PENDING
   → repository.save(payment) — persist BEFORE processing (claim the idempotency key)

3. SUBMIT TO THREAD POOL
   → CompletableFuture.runAsync(() -> processPayment(...), paymentExecutor)
   → Return PENDING payment to caller immediately (async flow)

4. [On worker thread] WALLET DEBIT
   → wallet.debit(amountPaise) — CAS loop, atomic
   → If insufficient: markFailed(), save, notify, return

5. MARK PROCESSING
   → payment.markProcessing() — synchronized state transition
   → repository.save(payment)

6. GATEWAY CALL WITH RETRY
   → callGatewayWithRetry(payment, maxAttempts=3)
   → Exponential backoff on failure

7. UPDATE FINAL STATUS
   → markSuccess() or markFailed()
   → If failed and wallet was debited: rollbackWallet()
   → repository.save(payment)

8. NOTIFY USER (async)
   → CompletableFuture.runAsync(notifier::notify, notificationExecutor)
   → Does not block the payment thread
```

---

**Q: Why does `initiatePayment()` return before processing is complete?**

The method returns the `Payment` in `PENDING` state immediately after submitting to the thread pool.

Benefits:
- HTTP request returns fast (< 50ms) — good user experience
- Payment processing (gateway call, retries) happens in background — can take seconds
- Client polls `/payments/{id}` for status updates, or receives a webhook

This is the standard pattern for payment systems — synchronous initiation, asynchronous processing, webhook-based completion notification.

---

**Q: What is the compensating transaction (rollback)? When does it trigger?**

If wallet debit **succeeds** but the gateway call ultimately **fails** after all retries, the money was deducted from the user's wallet but the payment didn't go through. We must credit it back.

```java
private void rollbackWallet(PaymentRequest request) {
    walletRepo.findByUserId(request.getPayerId())
        .ifPresent(wallet -> {
            wallet.credit(amountPaise); // atomic addAndGet — always safe
            walletRepo.save(wallet);
        });
}
```

`credit()` uses `AtomicLong.addAndGet()` — unconditionally atomic, never fails. This is safe to retry.

The risk: if the rollback itself fails (server crash), the user's money is stuck. Production solution: **outbox pattern** — write the intended rollback as a pending event to the DB inside the same transaction as `markFailed()`. A background job retries it until success.

---

## 7. Design Patterns Used

---

**Q: Which design patterns are present in this system?**

| Pattern | Where used | Why |
|---|---|---|
| **Repository** | `PaymentRepository`, `WalletRepository` | Decouples business logic from storage. Swap MySQL for Postgres with zero service-layer changes. |
| **Strategy** | `PaymentGateway` interface | Swap Razorpay for Stripe by injecting a different implementation. No `if/else` in service. |
| **Factory Method** | `Money.of(double, String)` | Controlled construction with validation. Hides `BigDecimal` conversion complexity. |
| **Value Object** | `Money` | Immutable, equality by value, safe to share across threads. |
| **Observer / Event-driven** | `PaymentEventBus` | Decouples payment processing from downstream reactions (notifications, ledger updates). |
| **Producer-Consumer** | `BlockingQueue` in event bus | Decouples event producers (service threads) from consumers (worker threads). |
| **Template Method** | `callGatewayWithRetry()` | Fixed algorithm structure (loop → call → check → backoff) with the gateway call as a pluggable step. |

---

**Q: What is the Dependency Inversion Principle and where is it applied?**

High-level modules should not depend on low-level modules. Both should depend on abstractions.

`PaymentService` depends on:
- `PaymentGateway` (interface) — NOT on `RazorpayGateway` directly
- `PaymentRepository` (interface) — NOT on `MySQLPaymentRepository` directly
- `NotificationService` (interface) — NOT on `TwilioSMSService` directly

Benefits:
- Swap implementations without changing `PaymentService`
- Inject mocks in unit tests — `PaymentService` is 100% testable without a real database or gateway
- Follows Open/Closed Principle — open for extension (new gateway), closed for modification

---

## 8. Failure Scenarios

---

**Q: What happens if the server crashes after wallet debit but before the gateway call?**

Payment is in state `PROCESSING` in the DB. Wallet balance is already debited.

On restart, a **reconciliation job** scans for payments stuck in `PROCESSING` for more than N minutes. It retries the gateway call or marks them `FAILED` and triggers wallet rollback.

This is why we save `updatedAt` — the reconciliation job uses it to detect stuck payments.

---

**Q: What if two threads try to process the same payment simultaneously?**

`Payment.markProcessing()` is `synchronized`. The first thread transitions `PENDING → PROCESSING`. The second thread hits the guard:

```java
if (status != PaymentStatus.PENDING)
    throw new IllegalStateException("Can only process a PENDING payment");
```

It throws. The `CompletableFuture.exceptionally()` handler catches it and marks the payment `FAILED`. Only one thread ever processes a given payment.

---

**Q: What happens if the notification service is down?**

Notification is async and isolated. Its failure is caught by `.exceptionally()` and logged. The payment status is already `SUCCESS` in the DB — it is unaffected.

A retry queue for failed notifications runs independently. The user might receive their SMS slightly late — but their money moved correctly.

---

## 9. Rapid Fire — One-Liners

| Question | Answer |
|---|---|
| Why `AtomicLong` not `synchronized` for balance? | Lock-free CAS — no thread ever blocks, no deadlock possible, higher throughput |
| Why `BlockingQueue` not `ArrayList`? | Thread-safe + blocking semantics + built-in backpressure |
| Why `ConcurrentHashMap` not `HashMap`? | `HashMap` corrupts under concurrent writes — `ConcurrentHashMap` is bucket-locked and safe |
| Why `volatile` on `status`? | Forces cache flush — all CPU cores see the latest value, not a stale cached one |
| Why `CompletableFuture` for notifications? | Async fire-and-forget — notification failure must not fail or delay the payment |
| Why save payment BEFORE gateway call? | Claim idempotency key first — prevents duplicate processing on concurrent retries |
| Why bounded thread pool queue? | Prevents OOM under surge — bounded queue + CallerRunsPolicy = natural backpressure |
| What prevents double charge on retry? | Idempotency key — same key returns cached result, no second processing |
| What is a compensating transaction? | A rollback action that undoes a step when a later step in a saga fails |
| Why `record` for `GatewayResponse`? | Immutable data carrier — auto-generates constructor, getters, equals, hashCode |

---

## 10. System Design Extensions

---

**Q: How would you scale this to 1 million TPS?**

- Replace in-memory repository with a distributed DB (CockroachDB, YugabyteDB) with optimistic locking
- Replace `BlockingQueue` with a distributed message queue (Kafka, SQS)
- Replace in-process retry with a Kafka consumer with retry topics
- Add Redis for idempotency key lookups (sub-millisecond, distributed)
- Add a Circuit Breaker (Resilience4j) around gateway calls
- Deploy multiple stateless service instances behind a load balancer

---

**Q: How would you make the wallet debit and gateway call atomic? (Distributed transaction problem)**

You cannot use a database transaction across a wallet DB and an external gateway — they are different systems.

Solution: **Saga Pattern (Choreography-based)**

```
Step 1: Debit wallet         → publish "WalletDebited" event
Step 2: Call gateway         → on success: publish "PaymentSucceeded"
                             → on failure: publish "PaymentFailed" → triggers WalletCreditBack
Step 3: Credit wallet back   → compensating transaction on failure
```

Each step is its own local transaction. Failures trigger compensating events. An **outbox table** ensures events are never lost even if the service crashes mid-saga.

---

**Q: How would you add fraud detection without slowing down payments?**

Async, post-processing approach:

1. Payment succeeds and `PaymentSucceeded` event is published to Kafka
2. Fraud Detection Service consumes the event **asynchronously** — does ML scoring, rule evaluation
3. If fraudulent: trigger a hold/refund, alert ops team
4. P99 payment latency is unaffected — fraud check runs in parallel

For high-risk payments (large amounts, new accounts), you can do a **synchronous pre-check** with a 50ms timeout — if it times out, allow the payment and flag for async review.

---

*Built with Java — covers `AtomicLong`, `volatile`, `synchronized`, `CompletableFuture`, `BlockingQueue`, `ConcurrentHashMap`, `ThreadPoolExecutor`, idempotency, exponential backoff, saga pattern, and SOLID principles.*