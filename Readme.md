# UAV Ground Control Station Simulator

A Java-based UAV Ground Control Station simulation project built to demonstrate object-oriented software engineering, layered architecture, telemetry simulation, mission management, alert evaluation, unit testing, and Continuous Integration practices.

The project currently runs as a console-based simulation. It models the backend/domain logic of a simplified UAV monitoring and mission control system. The main focus is not visual design, but clean software structure, testable business rules, and realistic domain modeling.

---

## Table of Contents

- [Overview](#overview)
- [Project Purpose](#project-purpose)
- [Main Capabilities](#main-capabilities)
- [Technology Stack](#technology-stack)
- [Project Architecture](#project-architecture)
- [Package Structure](#package-structure)
- [Domain Model](#domain-model)
- [Telemetry Simulation](#telemetry-simulation)
- [Mission Management](#mission-management)
- [Alert Evaluation](#alert-evaluation)
- [Console Simulation Flow](#console-simulation-flow)
- [Validation Rules](#validation-rules)
- [Unit Testing](#unit-testing)
- [Continuous Integration](#continuous-integration)
- [How to Run](#how-to-run)
- [How to Run Tests](#how-to-run-tests)
- [Sample Console Output](#sample-console-output)
- [Design Decisions](#design-decisions)
- [Current Project Status](#current-project-status)
- [License](#license)

---

## Overview

This project simulates the core software flow of a UAV Ground Control Station.

The application creates a simulated UAV, assigns a mission with multiple waypoints, generates telemetry data, evaluates system alerts, and prints the simulation output to the console in a readable format.

The project demonstrates how a UAV-oriented software system can be structured using Java, object-oriented programming principles, service separation, enum-based state modeling, validation logic, and unit tests.

The current implementation focuses on the backend/domain side of the system. It can later be extended with a JavaFX-based HMI dashboard, but the existing version already includes the main simulation logic and business rules.

---

## Project Purpose

The purpose of this project is to build a portfolio-level Java application that demonstrates:

- Object-oriented software development with Java
- Domain-driven thinking for UAV-related concepts
- Layered software architecture
- Mission and waypoint modeling
- Simulated telemetry generation
- Alert detection based on telemetry values
- Controlled mission state transitions
- Unit testing with JUnit 5
- GitHub Actions CI pipeline
- Clean project structure and readable code organization

This project is especially suitable for demonstrating Java, OOP, HMI-related backend logic, simulation logic, and software engineering fundamentals.

---

## Main Capabilities

The current version of the project includes the following capabilities:

- Creates a simulated UAV object
- Generates realistic telemetry data
- Models flight modes and GPS status using enums
- Creates missions assigned to UAVs
- Adds ordered waypoints to missions
- Controls mission state transitions
- Evaluates telemetry data and generates alerts
- Prints formatted UAV, mission, telemetry, and alert data to the console
- Validates domain objects against invalid data
- Includes unit tests for domain and service behavior
- Runs tests automatically through GitHub Actions CI

---

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language |
| Maven | Build and dependency management |
| JUnit 5 | Unit testing |
| GitHub Actions | Continuous Integration |
| Java Time API | Timestamp handling |
| Java Collections | Mission and waypoint management |
| Java Enum Types | Type-safe state modeling |
| StringBuilder / Text Blocks | Console output formatting |

---

## Project Architecture

The project follows a simple layered architecture.

The main layers are:

```text
Main
 │
 ▼
Console Layer
 │
 ▼
Application Layer
 │
 ▼
Domain Layer
```

### High-Level Flow

```text
Main
 └── SimulationRunner
      ├── Creates demo UAV
      ├── Creates demo mission
      ├── Adds waypoints
      ├── Starts mission
      ├── Generates telemetry
      ├── Evaluates alerts
      └── Sends output to ConsoleFormatter
```

### Component Interaction

```text
Main
 ↓
SimulationRunner
 ↓
TelemetrySimulator ─────> TelemetryData
AlertService ───────────> Alert
MissionService ─────────> Mission / Waypoint
ConsoleFormatter ───────> Console Output
```

---

## Package Structure

The project is organized as follows:

```text
src
├── main
│   └── java
│       └── com
│           └── onur
│               └── uav
│                   ├── Main.java
│                   │
│                   ├── console
│                   │   ├── ConsoleFormatter.java
│                   │   └── SimulationRunner.java
│                   │
│                   ├── application
│                   │   └── service
│                   │       ├── AlertService.java
│                   │       ├── MissionService.java
│                   │       └── TelemetrySimulator.java
│                   │
│                   └── domain
│                       ├── model
│                       │   ├── Alert.java
│                       │   ├── Mission.java
│                       │   ├── TelemetryData.java
│                       │   ├── Uav.java
│                       │   └── Waypoint.java
│                       │
│                       └── enums
│                           ├── AlertSeverity.java
│                           ├── AlertType.java
│                           ├── FlightMode.java
│                           ├── GpsStatus.java
│                           └── MissionStatus.java
│
└── test
    └── java
        └── com
            └── onur
                └── uav
                    ├── application
                    │   └── service
                    │       ├── AlertServiceTest.java
                    │       ├── MissionServiceTest.java
                    └── domain
                        └── model
                            └── WaypointTest.java
```

---

## Layer Responsibilities

### Main Layer

The `Main` class is responsible only for bootstrapping the application.

It creates the required services and starts the simulation runner.

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {
        SimulationRunner simulationRunner = new SimulationRunner(
                new TelemetrySimulator(),
                new AlertService(),
                new MissionService(),
                new ConsoleFormatter()
        );

        simulationRunner.run();
    }
}
```

The `Main` class does not include business logic, formatting logic, telemetry rules, or mission rules.

---

### Console Layer

The console layer contains classes related to running and displaying the simulation.

Current classes:

```text
SimulationRunner
ConsoleFormatter
```

#### `SimulationRunner`

Responsible for managing the simulation flow:

- Creates demo UAV data
- Creates demo mission data
- Adds waypoints
- Starts the mission
- Generates telemetry periodically
- Evaluates alerts
- Sends results to the formatter

#### `ConsoleFormatter`

Responsible for formatting output for the console:

- UAV information
- Mission information
- Waypoint list
- Telemetry information
- Alert information

This keeps output formatting separate from business logic.

---

### Application Layer

The application layer contains service classes that operate on domain models.

Current services:

```text
TelemetrySimulator
AlertService
MissionService
```

#### `TelemetrySimulator`

Generates simulated telemetry data for a UAV.

#### `AlertService`

Evaluates telemetry values and creates alert objects when abnormal conditions are detected.

#### `MissionService`

Creates missions, adds waypoints, manages mission state transitions, and returns ordered waypoints.

---

### Domain Layer

The domain layer contains the core business models and enums.

Main domain models:

```text
Uav
TelemetryData
Mission
Waypoint
Alert
```

Main enums:

```text
FlightMode
GpsStatus
MissionStatus
AlertType
AlertSeverity
```

The domain layer represents the main concepts of the UAV simulation system.

---

## Domain Model

### Uav

The `Uav` class represents the simulated unmanned aerial vehicle.

It contains basic UAV metadata:

- UAV ID
- Call sign
- Model
- Serial number
- Active status

Example:

```java
Uav uav = new Uav(
        "UAV-001",
        "SIM-UAV-01",
        "Training UAV Simulator",
        "SIM-2026-0001",
        true
);
```

The class also includes behavior for activating and deactivating the UAV:

```java
uav.activate();
uav.deactivate();
```

---

### TelemetryData

The `TelemetryData` class represents the UAV’s telemetry at a specific point in time.

It contains:

- UAV ID
- Latitude
- Longitude
- Altitude in meters
- Ground speed in km/h
- Heading in degrees
- Battery percentage
- Link quality percentage
- Flight mode
- GPS status
- Timestamp

Example:

```java
TelemetryData telemetryData = new TelemetryData(
        "UAV-001",
        40.9923,
        29.1245,
        1200.0,
        140.0,
        90.0,
        85,
        92,
        FlightMode.AUTO,
        GpsStatus.LOCKED,
        LocalDateTime.now()
);
```

---

### Mission

The `Mission` class represents a UAV mission.

It contains:

- Mission ID
- Mission name
- Assigned UAV ID
- Mission status
- Waypoints
- Created timestamp
- Updated timestamp

Supported mission states:

```text
PLANNED
UPLOADED
IN_PROGRESS
PAUSED
COMPLETED
ABORTED
```

Mission state transitions are controlled through methods instead of direct field modification:

```java
mission.markAsUploaded();
mission.start();
mission.pause();
mission.complete();
mission.abort();
```

This prevents invalid state changes.

---

### Waypoint

The `Waypoint` class represents a mission route point.

It contains:

- Waypoint ID
- Latitude
- Longitude
- Target altitude
- Sequence number

Example:

```java
Waypoint waypoint = new Waypoint(
        "WP-001",
        40.9923,
        29.1245,
        1200.0,
        1
);
```

Waypoints are ordered by `sequenceNumber`.

---

### Alert

The `Alert` class represents a system warning or critical condition.

It contains:

- Alert type
- Alert severity
- Alert message
- Created timestamp

Example alert output:

```text
WARNING - BATTERY_LOW: Battery level is below 20% | 2026-05-16T14:20:11
```

---

## Telemetry Simulation

The `TelemetrySimulator` service generates telemetry data for a UAV.

Generated values include:

| Field | Description |
|---|---|
| Latitude | Simulated UAV latitude |
| Longitude | Simulated UAV longitude |
| Altitude | UAV altitude in meters |
| Ground speed | UAV ground speed in km/h |
| Heading | UAV heading in degrees |
| Battery | Battery percentage |
| Link quality | Communication link quality |
| Flight mode | Current flight mode |
| GPS status | Current GPS status |
| Timestamp | Telemetry creation time |

Example usage:

```java
TelemetrySimulator telemetrySimulator = new TelemetrySimulator();
TelemetryData telemetryData = telemetrySimulator.generate(uav);
```

The generated values are constrained to expected ranges so that the output remains realistic and valid.

---

## Mission Management

Mission management is handled by `MissionService`.

The service supports:

- Creating a mission
- Adding waypoints
- Uploading a mission
- Starting a mission
- Pausing a mission
- Completing a mission
- Aborting a mission
- Returning waypoints ordered by sequence number

Example:

```java
Mission mission = missionService.createMission(
        "Training Area Patrol",
        uav.getId()
);

missionService.addWaypoint(
        mission,
        new Waypoint("WP-001", 40.9923, 29.1245, 1200.0, 1)
);

missionService.uploadMission(mission);
missionService.startMission(mission);
```

### Mission State Flow

```text
PLANNED
   ↓
UPLOADED
   ↓
IN_PROGRESS
   ↓
COMPLETED
```

A mission can also be paused:

```text
IN_PROGRESS
   ↓
PAUSED
   ↓
IN_PROGRESS
```

A mission can be aborted unless it is already completed:

```text
PLANNED / UPLOADED / IN_PROGRESS / PAUSED
   ↓
ABORTED
```

---

## Alert Evaluation

Alert evaluation is handled by `AlertService`.

The service analyzes telemetry data and creates alerts based on predefined rules.

Example:

```java
List<Alert> alerts = alertService.evaluate(telemetryData);
```

### Current Alert Rules

| Condition | Alert Type | Severity |
|---|---|---|
| Battery below 20% | `BATTERY_LOW` | `WARNING` |
| Link quality below 40% | `LINK_QUALITY_LOW` | `CRITICAL` |
| GPS status is weak | `GPS_SIGNAL_WEAK` | `WARNING` |
| GPS status is lost | `GPS_SIGNAL_LOST` | `CRITICAL` |
| Altitude exceeds 1500 meters | `ALTITUDE_LIMIT_EXCEEDED` | `WARNING` |
| Flight mode is emergency | `EMERGENCY_MODE_ACTIVE` | `CRITICAL` |

Example alert formatting:

```java
builder.append("%s - %s: %s | %s%n".formatted(
        alert.getAlertSeverity(),
        alert.getAlertType(),
        alert.getMessage(),
        alert.getCreatedAt()
));
```

This design keeps alert rules separate from telemetry data.

---

## Console Simulation Flow

The console simulation flow is managed by `SimulationRunner`.

The current flow is:

```text
1. Create demo UAV
2. Create demo mission
3. Add waypoints
4. Upload mission
5. Start mission
6. Print UAV and mission information
7. Generate telemetry data
8. Evaluate alerts
9. Print telemetry and alerts
10. Repeat telemetry simulation
```

The `ConsoleFormatter` class formats each output section:

- UAV info
- Mission info
- Waypoints
- Telemetry
- Alerts

This prevents `Main.java` from becoming large and difficult to read.

---

## Validation Rules

The project includes validation rules in domain models to prevent invalid data.

### TelemetryData Validation

`TelemetryData` validates:

| Field | Rule |
|---|---|
| UAV ID | Cannot be null or blank |
| Battery percentage | Must be between 0 and 100 |
| Link quality percentage | Must be between 0 and 100 |
| Heading degrees | Must be between 0 and 359 |

Example:

```java
if (batteryPercentage < 0 || batteryPercentage > 100) {
    throw new IllegalArgumentException("Battery percentage must be between 0 and 100");
}
```

---

### Waypoint Validation

`Waypoint` validates:

| Field | Rule |
|---|---|
| Latitude | Must be between -90 and 90 |
| Longitude | Must be between -180 and 180 |
| Target altitude | Cannot be negative |
| Sequence number | Must be greater than zero |

Example:

```java
if (latitude < -90 || latitude > 90) {
    throw new IllegalArgumentException("Latitude must be between -90 and 90");
}
```

---

### Mission Validation

`Mission` validates:

| Field | Rule |
|---|---|
| Mission ID | Required |
| Mission name | Required |
| Assigned UAV ID | Required |
| Waypoints | Required before mission start |

The mission also protects invalid state transitions.

For example:

```java
if (this.waypoints.isEmpty()) {
    throw new IllegalStateException("Mission cannot be started without waypoints");
}
```

---

## Unit Testing

The project includes unit tests for important service and domain behavior.

### Test Coverage

Current test coverage includes:

- Alert evaluation rules
- Mission creation
- Mission state transitions
- Mission waypoint ordering
- Waypoint validation
- Telemetry data validation
- UAV activation and deactivation
- Telemetry simulator value ranges

### Test Classes

```text
AlertServiceTest
MissionServiceTest
WaypointTest
```

---

### Example Alert Test

```java
@Test
void shouldCreateBatteryLowAlertWhenBatteryIsBelowThreshold() {
    TelemetryData telemetryData = createTelemetryData(
            19,
            90,
            GpsStatus.LOCKED,
            FlightMode.AUTO,
            1200.0
    );

    List<Alert> alerts = alertService.evaluate(telemetryData);

    assertTrue(
            containsAlertType(alerts, AlertType.BATTERY_LOW),
            "Expected BATTERY_LOW alert when battery is below 20%"
    );
}
```

---

### Example Mission Test

```java
@Test
void shouldStartUploadedMissionWithWaypoints() {
    Mission mission = createMissionWithWaypoint();

    missionService.uploadMission(mission);
    missionService.startMission(mission);

    assertEquals(MissionStatus.IN_PROGRESS, mission.getStatus());
}
```

---

### Example Waypoint Validation Test

```java
@Test
void shouldThrowExceptionWhenLatitudeIsGreaterThan90() {
    IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Waypoint("WP-001", 91.0, 29.1245, 1200.0, 1)
    );

    assertEquals("Latitude must be between -90 and 90", exception.getMessage());
}
```

---

## Continuous Integration

The project uses GitHub Actions for Continuous Integration.

The CI pipeline automatically runs on every push and pull request.

Current CI behavior:

```text
1. Checkout repository
2. Set up JDK 21
3. Cache Maven dependencies
4. Run Maven tests
```

### GitHub Actions Workflow

```yaml
name: Java CI with Maven

on:
  push:
  pull_request:

jobs:
  build:
    name: Build and Test
    runs-on: ubuntu-latest

    steps:
      - name: Checkout repository
        uses: actions/checkout@v4

      - name: Set up JDK 21
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '21'
          cache: maven

      - name: Run unit tests
        run: mvn clean test
```

This ensures that each change is automatically compiled and tested before being considered stable.

---

## How to Run

### Prerequisites

Make sure the following tools are installed:

- Java 21
- Maven
- Git

Check Java version:

```bash
java -version
```

Check Maven version:

```bash
mvn -version
```

---

### Clone the Repository

```bash
git clone https://github.com/onurinan/-uav-ground-control-simulator.git
cd REPOSITORY
```

---

### Run from IDE

The simplest way to run the application is from your IDE.

Run the following class:

```text
com.onur.uav.Main
```

---

### Run with Maven

If your project includes the Maven Exec Plugin, run:

```bash
mvn compile exec:java
```

If the Maven Exec Plugin is not configured, run the project from your IDE.

---

## How to Run Tests

Run all unit tests:

```bash
mvn test
```

Run a clean test cycle:

```bash
mvn clean test
```

---

## Sample Console Output

Example output from the current simulation:

```text
---------- UAV INFO ----------
ID: UAV-001
Call Sign: SIM-UAV-01
Model: Training UAV Simulator
Active: true

---------- MISSION INFO ----------
ID: MIS-A3F91C2B
Name: Training Area Patrol
Assigned UAV: UAV-001
Status: IN_PROGRESS
Waypoint Count: 3
Created At: 2026-05-16T14:18:40.120
Updated At: 2026-05-16T14:18:40.140

---------- WAYPOINTS ----------
[1] WP-001 | Lat: 40.992300 | Lon: 29.124500 | Alt: 1200.0 m
[2] WP-002 | Lat: 40.997500 | Lon: 29.129000 | Alt: 1300.0 m
[3] WP-003 | Lat: 41.002000 | Lon: 29.134000 | Alt: 1250.0 m

---------- TELEMETRY ----------
UAV ID: UAV-001
Latitude: 41.003271
Longitude: 29.129902
Altitude: 1302.5 m
Speed: 144.8 km/h
Heading: 210.3°
Battery: 74%
Link Quality: 82%
Flight Mode: AUTO
GPS Status: LOCKED
Timestamp: 2026-05-16T14:18:41.142

---------- ALERTS ----------
No active alerts.
```

Example output with alerts:

```text
---------- TELEMETRY ----------
UAV ID: UAV-001
Latitude: 40.998421
Longitude: 29.131245
Altitude: 1542.7 m
Speed: 184.2 km/h
Heading: 211.6°
Battery: 17%
Link Quality: 34%
Flight Mode: HOLD
GPS Status: WEAK
Timestamp: 2026-05-16T14:20:11.112

---------- ALERTS ----------
WARNING - BATTERY_LOW: Battery level is below 20% | 2026-05-16T14:20:11.113
CRITICAL - LINK_QUALITY_LOW: Link quality is critically low | 2026-05-16T14:20:11.113
WARNING - GPS_SIGNAL_WEAK: GPS signal is weak | 2026-05-16T14:20:11.113
WARNING - ALTITUDE_LIMIT_EXCEEDED: Altitude limit exceeded | 2026-05-16T14:20:11.113
```

---

## Design Decisions

### Object-Oriented Domain Modeling

The project models real system concepts as Java classes.

Examples:

```text
Uav              -> simulated aerial vehicle
TelemetryData    -> current UAV telemetry
Mission          -> UAV mission plan
Waypoint         -> route point
Alert            -> warning or critical event
```

This keeps the code close to the problem domain and makes the system easier to understand.

---

### Enum-Based State Modeling

The project uses enums instead of raw strings for important states.

Examples:

```java
public enum FlightMode {
    MANUAL,
    AUTO,
    GUIDED,
    HOLD,
    RETURN_TO_HOME,
    LANDING,
    EMERGENCY
}
```

Benefits:

- Prevents invalid string values
- Improves type safety
- Makes code easier to read
- Makes switch/condition logic safer

---

### Controlled Mission State Transitions

Mission status is not changed directly from outside the `Mission` model.

Instead, the model exposes behavior methods:

```java
markAsUploaded();
start();
pause();
complete();
abort();
```

This prevents invalid transitions such as:

```text
PLANNED -> COMPLETED
```

or:

```text
COMPLETED -> ABORTED
```

This design keeps mission rules inside the domain model.

---

### Service-Based Business Logic

Business operations are separated into services.

```text
TelemetrySimulator -> generates telemetry data
AlertService       -> evaluates telemetry and creates alerts
MissionService     -> manages mission operations
```

This approach keeps the domain models focused and makes business logic easier to test.

---

### Separate Console Formatting

Console output formatting is handled by `ConsoleFormatter`.

This prevents `Main.java` and `SimulationRunner.java` from becoming cluttered with output formatting code.

The result is cleaner and more maintainable code.

---

### Testable Design

The project separates responsibilities so that important logic can be tested independently.

Examples:

- `AlertService` can be tested without running the full simulation.
- `MissionService` can be tested without console output.
- `Waypoint` validation can be tested directly.
- `TelemetrySimulator` output ranges can be verified.

This improves confidence in the system behavior.

---

## Current Project Status

The project currently includes:

- Java-based UAV simulation core
- UAV domain model
- Telemetry data model
- Telemetry simulator service
- Mission and waypoint management
- Mission state transition rules
- Alert evaluation system
- Console-based simulation runner
- Console output formatter
- Unit tests with JUnit 5
- GitHub Actions CI workflow

The current implementation focuses on domain logic, application services, testability, and clean architecture.

## License

This project is created for educational and portfolio purposes.