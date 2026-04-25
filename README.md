# LLD Interview Solutions - Java

Comprehensive solutions for **31 Low-Level Design** interview questions asked by top tech companies (Google, Amazon, Microsoft, Meta, Uber, Goldman Sachs, etc.).

**397 Java files** covering every major LLD problem and design pattern you need for interviews.

Each solution includes clean OOP code, design patterns, and approach documentation in the Demo.java file.

## Study Tracker

If you want a cleaner, trackable notes sheet with direct links, use [STUDY_TRACKER.md](/Users/raushrak/Desktop/lld-interview-solutions/STUDY_TRACKER.md).

## How to Run

```bash
cd lld-interview-solutions
mvn compile

# Run any demo
java -cp target/classes lld.parkinglot.Demo
java -cp target/classes lld.cache.Demo
java -cp target/classes lld.chess.Demo
java -cp target/classes lld.stockexchange.Demo
# ... etc (every package has a Demo.java)
```

## Problems by Design Pattern

### Strategy

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Parking Lot** | `lld.parkinglot` | Multi-floor spot allocation, pricing strategies |
| **Elevator System** | `lld.elevator` | SCAN algorithm, nearest elevator selection |
| **Library Management** | `lld.librarymgmt` | Borrow/return, search strategies, copy tracking |
| **Chess Game** | `lld.chess` | Polymorphic piece movement, board state |
| **Movie Ticket Booking** | `lld.moviebooking` | Seat locking, atomic booking, seat types |
| **Tic-Tac-Toe** | `lld.tictactoe` | O(n) win detection, N-size board |
| **Splitwise** | `lld.splitwise` | Equal/Exact/Percent splits, pairwise balances |
| **Rate Limiter** | `lld.ratelimiter` | Token Bucket & Sliding Window algorithms |
| **Online Shopping** | `lld.onlineshopping` | Cart, checkout, payment strategy, stock mgmt |
| **Car Rental** | `lld.carrental` | Fleet management, reservations, daily rates |
| **Task Scheduler** | `lld.taskscheduler` | Priority queue, scheduled execution, concurrency |
| **Hotel Reservation** | `lld.hotelreservation` | Date range overlap, room availability search |
| **Food Delivery** | `lld.fooddelivery` | Order lifecycle, agent assignment strategy |
| **Calendar Scheduler** | `lld.calendarscheduler` | Time slot conflicts, room auto-allocation |
| **URL Shortener** | `lld.urlshortener` | Base62 encoding, counter-based, deduplication |
| **Amazon Locker** | `lld.amazonlocker` | Size-based allocation, OTP pickup, smallest-fit |
| **Notification System** | `lld.notification` | Multi-channel, priority routing, composable decorators |
| **Social Media (Twitter)** | `lld.socialmedia` | Follow graph, feed generation, likes/comments |
| **Airline Booking** | `lld.airlinebooking` | Seat maps, fare classes, boarding pass builder |
| **Distributed Key-Value Store** | `lld.distributedkvstore` | Consistent hashing, replication, quorum reads/writes |

### State

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Elevator System** | `lld.elevator` | Movement and request handling change with elevator state |
| **ATM Machine** | `lld.atm` | State transitions, authentication, cash withdrawal flow |
| **Vending Machine** | `lld.vendingmachine` | Ready -> Selected -> Dispensing lifecycle |
| **Food Delivery** | `lld.fooddelivery` | Order lifecycle and delivery progression |

### Observer

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Library Management** | `lld.librarymgmt` | Event-driven updates around borrow/return flows |
| **Movie Ticket Booking** | `lld.moviebooking` | Booking notifications and seat status updates |
| **Pub-Sub System** | `lld.pubsub` | Topic-based messaging, subscriber management |
| **Task Scheduler** | `lld.taskscheduler` | Scheduled execution and listener-style updates |
| **Hotel Reservation** | `lld.hotelreservation` | Availability and booking-related notifications |
| **Calendar Scheduler** | `lld.calendarscheduler` | Meeting updates and room allocation notifications |

### Chain of Responsibility

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **ATM Machine** | `lld.atm` | Cash denomination dispensing through handler chain |
| **Logging Framework** | `lld.loggingframework` | Log levels delegated across console/file handlers |

### Template Method

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Chess Game** | `lld.chess` | Shared movement flow with piece-specific rules |
| **Stack Overflow** | `lld.stackoverflow` | Shared vote/comment workflow with extensible steps |

### Command

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Stock Exchange** | `lld.stockexchange` | Price-time priority matching, order book, partial fills |

### Singleton

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Parking Lot** | `lld.parkinglot` | Centralized lot management instance |
| **Pub-Sub System** | `lld.pubsub` | Shared message broker coordination |
| **Logging Framework** | `lld.loggingframework` | Single logger entry point |

### Builder

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Card Game (Blackjack)** | `lld.cardgame` | Deck builder, hand value calc, game rules |
| **Airline Booking** | `lld.airlinebooking` | Seat maps, fare classes, boarding pass builder |

### Factory

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Snake & Ladder** | `lld.snakeladder` | Board entities and gameplay object creation |
| **Online Shopping** | `lld.onlineshopping` | Product/payment related object creation flows |
| **Car Rental** | `lld.carrental` | Vehicle and reservation object creation |

### Decorator

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **Notification System** | `lld.notification` | Logging/retry/channel behavior added compositionally |

### Composite

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **File System** | `lld.filesystem` | Tree structure, recursive size/search, uniform interface |

### Core OOP / Data Structure Focused

| Problem | Package | Key Concept |
|---------|---------|-------------|
| **LRU Cache** | `lld.cache` | HashMap + Doubly Linked List, O(1) ops |
| **Design HashMap** | `lld.hashmap` | Hashing, chaining, dynamic resizing, O(1) avg |

## Design Patterns Covered

Every major GoF pattern used in interviews is demonstrated:

| Pattern | Type | Where Demonstrated | When to Use |
|---------|------|-------------------|-------------|
| **Strategy** | Behavioral | Pricing, Search, Split, Payment, Agent Assignment, Feed | Multiple interchangeable algorithms |
| **State** | Behavioral | ATM, Vending Machine, Order Status | Object behavior depends on internal state |
| **Observer** | Behavioral | Pub-Sub, Booking notifications | Notify multiple objects of changes |
| **Chain of Responsibility** | Behavioral | Cash Dispenser, Log Handlers | Sequential processing with conditions |
| **Template Method** | Behavioral | Votable (Stack Overflow), Sliding Pieces (Chess) | Shared algorithm skeleton with variable steps |
| **Command** | Behavioral | Stock Exchange (orders as commands) | Encapsulate requests as objects |
| **Singleton** | Creational | Logger, ParkingLot, MessageBroker | Exactly one instance needed |
| **Builder** | Creational | Deck.Builder, BoardingPass.Builder | Complex object construction with many params |
| **Factory** | Creational | Board entities, Vehicles, Pieces | Encapsulate object creation |
| **Decorator** | Structural | LoggingDecorator, RetryDecorator (Notifications) | Add behavior without modifying existing code |
| **Composite** | Structural | File System (File + Directory tree) | Tree structures, uniform interface |

## How to Approach LLD in Interviews

### Step-by-Step Framework (30 min)

1. **Clarify Requirements** (2-3 min)
   - Ask about core use cases (not all features)
   - Identify actors (users, admins, system)
   - Ask about scale & constraints

2. **Identify Core Entities** (2-3 min)
   - List the main objects/nouns
   - Define relationships (has-a, is-a)
   - Identify enums and value objects

3. **Define APIs / Key Methods** (2-3 min)
   - What are the main operations?
   - What are the inputs/outputs?

4. **Apply Design Patterns** (2-3 min)
   - Strategy: multiple algorithms (pricing, search, assignment)
   - State: object behavior changes with state (ATM, vending machine)
   - Observer: notify on events (booking confirmed, order status)
   - Singleton: single instance (logger, broker, parking lot)
   - Chain of Responsibility: sequential processing (cash dispenser, log handlers)
   - Builder: complex object with many optional fields (boarding pass, query)
   - Decorator: add behavior without modifying (logging, retry, rate limit)
   - Composite: tree structures (file system, org chart)

5. **Write Code** (15-20 min)
   - Start with models/enums, then services
   - Focus on core logic, not boilerplate
   - Show extensibility via interfaces

6. **Discuss Trade-offs** (2-3 min)
   - Thread safety considerations
   - Scalability concerns
   - What would change at scale

### SOLID Principles Quick Reference

| Principle | Meaning | Example in This Repo |
|-----------|---------|---------------------|
| **S** - Single Responsibility | One class, one reason to change | Board vs Game vs Player in Chess |
| **O** - Open/Closed | Open for extension, closed for modification | PricingStrategy interface (add new without changing existing) |
| **L** - Liskov Substitution | Subtypes must be substitutable | All Piece subclasses work in Piece references |
| **I** - Interface Segregation | No client forced to depend on unused methods | RateLimiter has only allowRequest() |
| **D** - Dependency Inversion | Depend on abstractions, not concretions | Services depend on Strategy interfaces, not concrete classes |

## Project Structure

```
src/main/java/lld/
├── parkinglot/          Parking Lot System
├── elevator/            Elevator System
├── librarymgmt/         Library Management
├── chess/               Chess Game
├── atm/                 ATM Machine
├── vendingmachine/      Vending Machine
├── moviebooking/        Movie Ticket Booking
├── snakeladder/         Snake & Ladder
├── tictactoe/           Tic-Tac-Toe
├── cache/               LRU Cache
├── splitwise/           Expense Sharing (Splitwise)
├── ratelimiter/         Rate Limiter
├── onlineshopping/      Online Shopping
├── carrental/           Car Rental
├── pubsub/              Pub-Sub Messaging
├── loggingframework/    Logging Framework
├── taskscheduler/       Task Scheduler
├── hotelreservation/    Hotel Reservation
├── fooddelivery/        Food Delivery
├── calendarscheduler/   Calendar/Meeting Scheduler
├── hashmap/             Design HashMap
├── urlshortener/        URL Shortener
├── stackoverflow/       Stack Overflow Q&A
├── amazonlocker/        Amazon Locker
├── stockexchange/       Stock Exchange
├── notification/        Notification System
├── socialmedia/         Social Media (Twitter)
├── filesystem/          File System
├── cardgame/            Card Game (Blackjack)
├── airlinebooking/      Airline Booking
└── distributedkvstore/  Distributed Key-Value Store
```

**Total: 31 problems | 11 design patterns | 30+ companies covered**
