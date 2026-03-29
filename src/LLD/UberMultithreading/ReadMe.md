Clarify Requirement:-
  Functional Requirement:-
    1. Rider can request a ride.
    2. Driver can become available.
    3. System finds nearest available driver
    4. Once matched -> driver becomes unavailable
    5. Multiple requests happen concurrently

  Non-Functional Requirement:-
    1. Thread safe
    2. Low latency matching
    3. Avoid double booking a driver
    4. Scalable
  

Identify Core Entities:-
    Rider, Driver, Location, Ride, RideMatchingService, DriverRegistry

Identify Shared Resources:-
    Available Drivers Pool, Active Rides

Choose Thread Safe Data Structures:-
    ConcurrentHashMap<T,T>

Design Driver Registry

Ride Matching Service
    



