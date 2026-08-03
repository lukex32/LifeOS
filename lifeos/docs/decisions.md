# Architecture Decisions

## 001 - Single Maven Project

Decision:
LifeOS will start as one Maven project.

Reason:
Simplifies development while keeping internal separation.

Future:
Large modules may become separate Maven modules.


## 002 - Core and Modules

Decision:
LifeOS uses a core system with independent modules.

Reason:
Allows features to grow independently.


## 003 - Module Communication

Decision:
Modules communicate through Core APIs/interfaces.

Reason:
Avoids tight coupling.


## 004 - Module Data Ownership

Decision:
Each module owns its domain data.

Reason:
Improves separation and future scalability.


## 005 - Single User Initially

Decision:
LifeOS starts with one user profile.

Reason:
Avoids unnecessary complexity.

Future:
Architecture should allow multiple profiles.


## 006 - Dashboard UI

Decision:
LifeOS uses a dashboard as the main interface.

Reason:
Matches the "personal operating system" concept.


## 007 - Manual Module Registration

Decision:
Modules are registered manually in v1.

Reason:
Avoids unnecessary plugin-system complexity.

Future:
Automatic discovery may be added.