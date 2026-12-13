# Bug Tracking Application

A lightweight, console-based **Bug Tracking System** built in Java that demonstrates core issue-tracking concepts including project management, issue lifecycle, role-based assignments, and reporting.

---

## 📋 Overview

This application simulates a real-world bug tracking workflow where teams can:
- Create and manage software projects
- Report bugs and tasks with severity levels
- Assign issues to team members based on roles (QA, Developer, Manager)
- Track issue status through a defined workflow
- Generate dashboard views and severity reports

---

## 🏗️ Architecture

```
tracker/
├── TrackerAppMain.java    # Application entry point & demo
├── TrackerService.java    # Core business logic (factory & operations)
├── Project.java           # Project aggregate (team + backlog)
├── Issue.java             # Base issue entity (bug/task common fields)
├── Bug.java               # Bug-specific issue type
├── Task.java              # Task-specific issue type
├── User.java              # Base user with role
├── Manager.java           # Manager with approval limits
└── Enums.java             # Domain enums (Severity, Status, Role, IssueType)
```

---

## 🎯 Key Features

| Feature | Description |
|---------|-------------|
| **Project Management** | Create projects with repository URLs; manage team members |
| **Issue Types** | `Bug` and `Task` — both extend `Issue` with type-specific display |
| **Severity Levels** | `LOW`, `MEDIUM`, `HIGH`, `CRITICAL` |
| **Status Workflow** | `NEW` → `IN_PROGRESS` → `RESOLVED` → `CLOSED` |
| **User Roles** | `QA`, `DEV`, `MANAGER` (with approval limits) |
| **Attachments & Tags** | Add files and labels to issues |
| **Dashboard** | Project overview with team size, backlog, and issue details |
| **Severity Reports** | Filter and display issues by severity |

---

## 🚀 Getting Started

### Prerequisites
- Java 17+ (uses `var`, `record`-ready, `LocalDateTime`)

### Compile & Run
```bash
# From the project root
javac tracker/*.java
java tracker.TrackerAppMain
```

### Sample Output
```
=== Project: Payment System (github.com/) ===
Team size: 3
Backlog: 2
[TASK] 
[Issue #101] Refactor login module | Severity: MEDIUM | Status: NEW | Assignee: Alice | Created: 2024-01-15T10:30 | Updated: 2024-01-15T10:30
[BUG] 
[Issue #100] NullPointer on checkout | Severity: CRITICAL | Status: IN_PROGRESS | Assignee: Bob | Created: 2024-01-15T10:30 | Updated: 2024-01-15T10:31
====================

=== Issues with severity CRITICAL ===
[BUG] 
[Issue #100] NullPointer on checkout | Severity: CRITICAL | Status: IN_PROGRESS | Assignee: Bob | Created: 2024-01-15T10:30 | Updated: 2024-01-15T10:31
```

---

## 💡 Design Highlights

- **Factory Pattern**: `TrackerService.createIssue()` uses method overloading to instantiate `Bug` or `Task` based on `IssueType`
- **Inheritance**: `Bug` and `Task` extend `Issue`, overriding `display()` for type-specific prefixes
- **Composition**: `Project` composes `List<Issue>` (backlog) and `List<User>` (team)
- **Immutable IDs**: `AtomicInteger` generates unique, thread-safe IDs for projects and issues
- **Audit Trail**: `createdAt` / `updatedAt` timestamps auto-update on mutations
- **Extensible Enums**: All domain classifications centralized in `Enums.java`

---

## 🔧 Extending the System

Ideas for future enhancements:
- Persist projects/issues to a database (H2, SQLite, PostgreSQL)
- Add a REST API layer (Spring Boot / Jakarta EE)
- Build a simple web UI (Thymeleaf, React, or Vaadin)
- Implement notifications (email, Slack) on status changes
- Add comment threads to issues
- Support sprints/milestones and burndown charts

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).

---

## 👤 Author

**Senthil Kumar** — [GitHub](https://github.com/senthil0905)

---

> **Caption**: *A clean, educational Java bug tracker demonstrating OOP principles, domain modeling, and workflow management — perfect for learning or as a foundation for a production issue tracker.*