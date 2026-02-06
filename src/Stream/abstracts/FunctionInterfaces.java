package Stream.abstracts;

@FunctionalInterface
interface Greeting {

    //you can have only one abstract method
    void sayHello(String name);

    // You can have multiple default methods
    default void sayBye(String name) {
        System.out.println("Bye, " + name + "!");
    }

    default void sayThanks(String name) {
        System.out.println("Thanks, " + name + "!");
    }

    // You can also have multiple static methods
    static void greetMorning(String name) {
        System.out.println("Good morning, " + name + "!");
    }

    static void greetEvening(String name) {
        System.out.println("Good evening, " + name + "!");
    }
}

public class FunctionInterfaces {
        public static void main(String[] args) {
            Greeting g = (name) -> System.out.println("Hello, " + name + "!");
            g.sayHello("Alice");         // Hello, Alice!
            g.sayBye("Alice");           // Bye, Alice!
            g.sayThanks("Alice");        // Thanks, Alice!

            Greeting.greetMorning("Alice");  // Good morning, Alice!
            Greeting.greetEvening("Alice");  // Good evening, Alice!
        }
}
//        | Interface       | Description                          | Abstract Method     |
//        | --------------- | ------------------------------------ | ------------------- |
//        | `Runnable`      | Represents a task without params     | `void run()`        |
//        | `Callable<V>`   | Task returning a result              | `V call()`          |
//        | `Consumer<T>`   | Accepts an argument, returns nothing | `void accept(T t)`  |
//        | `Supplier<T>`   | Provides a result                    | `T get()`           |
//        | `Function<T,R>` | Takes T, returns R                   | `R apply(T t)`      |
//        | `Predicate<T>`  | Takes T, returns boolean             | `boolean test(T t)` |
