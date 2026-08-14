# Smart Home Automation — Design Patterns in Java

A console-based smart home simulator that coordinates household devices in response to lifecycle events. The codebase demonstrates seven classic Gang-of-Four design patterns working together in a cohesive domain model.

## Overview

When events such as *going home*, *arriving home*, or *movement detected* occur, a central controller orchestrates the appropriate device actions — turning on heating, opening doors, brewing coffee, and more. Devices notify observers of every state change, producing a full audit trail.

## Design Patterns

| Pattern | Role in this project |
|---------|---------------------|
| **Strategy** | `CoffeeMaker` switches between weak (20 mg) and strong (40 mg) coffee strategies |
| **Observer** | Every device extends `Observable`; `MessageObserver` collects activity messages |
| **Mediator** | `HomeController` coordinates all devices without them referencing each other |
| **Factory** | `EventCommandFactory` creates the correct command for each event type |
| **Command** | One command class per event; `execute()` delegates to `HomeController` |
| **Builder** | `HomeControllerBuilder` assembles the controller with devices in known default states |
| **Adapter** | `HeatingSystemAdapter` wraps the third-party `LegacyHeatingSystem` API |

## Devices

| Device | Operations |
|--------|------------|
| AlarmSystem | Turn on, turn off, alarm |
| HeatingSystem | Turn on, turn off |
| FrontDoor | Open, close |
| Light | Turn on, turn off |
| CoffeeMaker | Create coffee, change brew strength |

## Events

| Event | Triggered actions |
|-------|-------------------|
| GoingHome | Turn on heating (if off) |
| ArrivesHome | Disable alarm, open door, brew coffee |
| Movement | Trigger alarm (if armed), turn on light |
| ChangeToHoliday | Switch coffee maker to weak mode |
| ChangeToWorkingDay | Switch coffee maker to strong mode |

## Architecture

```mermaid
flowchart LR
    App[Application] --> Factory[EventCommandFactory]
    Factory --> Cmd[EventCommand]
    Cmd --> HC[HomeController]
    HC --> Devices[Devices]
    Devices --> Obs[MessageObserver]
```

```
com.smarthome/
├── Application.java
├── commands/          # Command + Factory
├── controller/        # Mediator + Builder
└── domain/
    ├── devices/       # Device implementations + Adapter + Strategy
    └── observer/      # Observer pattern
```

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| JUnit Jupiter | 5.11.4 |
| AssertJ | 3.27.7 |
| Maven | 3.x |

## Getting Started

### Prerequisites

- JDK 21+
- Apache Maven 3.8+

### Build and test

```bash
mvn test
```

### Run the simulation

Run `com.smarthome.Application` from your IDE, or after building:

```bash
mvn -q package -DskipTests
java -cp target/classes com.smarthome.Application
```

The program replays a scripted sequence of events and prints device activity to the console.

### Sample output

```
--> Change to holiday event
[CoffeeMaker] change the type of coffee

--> Going home event
[HeatingSystem] turn on

--> Movement event
[Light] turn on

--> Arrive home event
[HomeController] nothing to do (alarm system is already turned off)
[FrontDoor] open
[CoffeeMaker] create coffee with 20 mg caffeine
```

## Default device state

On startup (via `HomeControllerBuilder`):

- Light — off
- AlarmSystem — off
- HeatingSystem — off
- FrontDoor — closed
- CoffeeMaker — strong coffee mode

## License

This project is licensed under the MIT License — see [LICENSE](LICENSE).

## Author

**Roman Sushkin** — [GitHub](https://github.com/roman-sushkin)
