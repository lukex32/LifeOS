# LifeOS Architecture

## Overview

LifeOS is a modular desktop application designed to help users organize,
track, and manage different aspects of their personal life.

The application consists of:

- Core system
- Independent modules
- Shared APIs


## High Level Structure

LifeOS

Core
|
|-- Application System
|-- User System
|-- Module Management
|-- Notifications
|-- Tags
|-- UI Shell
|
Modules
|
|-- Fitness
|-- Notes
|-- Calendar
|-- ...


## Core Responsibilities

The Core is responsible for functionality shared across all modules.

The Core contains:

- Application startup
- Configuration
- Module loading
- User management
- Settings
- Notifications
- Tags
- Dashboard UI


The Core does NOT contain:

- Fitness logic
- Notes logic
- Calendar logic
- Module-specific data


## Module Architecture

Every module follows the same internal structure:

module-name/

├── ui/
├── service/
├── repository/
└── model/


### UI

Responsible for displaying information and handling user interaction.


### Service

Contains business logic.

Example:

Workout calculations,
note processing,
calendar rules.


### Repository

Responsible for data access.

The repository communicates with the module database.


### Model

Contains the data objects used by the module.


## Communication Rules

Modules communicate with the Core through public APIs/interfaces.

Modules should not:

- Access other modules directly
- Access Core internal implementations
- Modify another module's data


Example:

Good:

Fitness → Core API → User System


Bad:

Fitness → Core Database


## Database Ownership

Each module owns its own domain data.

Example:

Fitness owns:

- Workout
- Exercise
- Training Plan


Notes owns:

- Note
- Category


Core owns:

- User
- Settings
- Application data


## UI Architecture

LifeOS uses a dashboard-based interface.

The Core manages:

- Main window
- Navigation
- Dashboard
- Module switching


Modules provide:

- Their own screens
- Their own UI components


## Future Expansion

Possible future improvements:

- Automatic module discovery
- Multiple user profiles
- External module packages
- Cloud synchronization