# 📘 RevConnect Project Documentation

---

## 📁 Project Structure

```text
RevConnect/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/revconnect/
│   │   │       ├── main/
│   │   │       │   └── MainApp.java
│   │   │
│   │   │       ├── dao/
│   │   │       │   ├── BusinessHourDAO.java
│   │   │       │   ├── CommentDAO.java
│   │   │       │   ├── ConnectionDAO.java
│   │   │       │   ├── FollowDAO.java
│   │   │       │   ├── HashtagDAO.java
│   │   │       │   ├── LikeDAO.java
│   │   │       │   ├── NotificationDAO.java
│   │   │       │   ├── PostDAO.java
│   │   │       │   ├── ProfileDAO.java
│   │   │       │   └── UserDAO.java
│   │   │
│   │   │       ├── model/
│   │   │       │   ├── BusinessHour.java
│   │   │       │   ├── BusinessProfile.java
│   │   │       │   ├── Comment.java
│   │   │       │   ├── CreatorProfile.java
│   │   │       │   ├── Post.java
│   │   │       │   ├── PostAnalytics.java
│   │   │       │   ├── Profile.java
│   │   │       │   ├── User.java
│   │   │       │   └── UserType.java
│   │   │
│   │   │       ├── service/
│   │   │       │   ├── BusinessHourService.java
│   │   │       │   ├── CommentService.java
│   │   │       │   ├── ConnectionService.java
│   │   │       │   ├── FollowService.java
│   │   │       │   ├── HashtagService.java
│   │   │       │   ├── LikeService.java
│   │   │       │   ├── NotificationService.java
│   │   │       │   ├── PostService.java
│   │   │       │   ├── ProfileService.java
│   │   │       │   └── UserService.java
│   │   │
│   │   │       └── util/
│   │   │           └── DBConnection.java
│   │   │
│   │   └── resources/
│   │       └── log4j2.xml
│   │
│   └── test/
│       └── java/com/revconnect/
│           ├── dao/
│           ├── integration/
│           ├── service/
│           └── test/
│
├── logs/
├── target/
├── docs/
├── pom.xml
└── .gitignore
```
## Module 1
### Purpose: Handles user authentication, registration, profile management, and account operations.
```text
UserManagement/
├── UserService.java        // User authentication and profile logic
├── UserDAO.java           // CRUD operations for User entity
├── User.java              // User entity model
├── ProfileService.java    // Profile management logic
├── ProfileDAO.java        // CRUD operations for Profile entity
└── Profile.java           // Profile entity model
```
## Module 2: Content Management Module
### Purpose: Manages posts, comments, likes, and content interactions.
```text
ContentManagement/
├── PostService.java       // Business logic for post operations
├── PostDAO.java          // DAO for CRUD operations on posts
├── Post.java             // Post entity model
├── CommentService.java   // Comment management logic
├── CommentDAO.java       // DAO for comment operations
├── Comment.java          // Comment entity model
├── LikeService.java      // Like/unlike logic
└── LikeDAO.java          // Like operations
```
## Module 3: Social Network Module
### Purpose: Handles social connections, follows, and relationship management.
```text

SocialNetwork/
├── ConnectionService.java  // Connection request/accept logic
├── ConnectionDAO.java     // Connection CRUD operations
├── Connection.java        // Connection entity model
├── FollowService.java     // Follow/unfollow logic
├── FollowDAO.java        // Follow operations
└── Follow.java           // Follow entity model
```
## Module 4: Notification Module
### Purpose: Manages system notifications and alerts.
```text
Notification/
├── NotificationService.java  // Notification generation logic
├── NotificationDAO.java     // Notification CRUD operations
└── Notification.java        // Notification entity model
```
## Module 5: Utility Module
### Purpose: Provides helper functionalities and shared utilities across the application.
```text
Utils/
├── DBConnection.java      // Database connection management
├── InputValidator.java    // Validates input formats and constraints
├── LoggerUtil.java        // Logging wrapper (Log4J)
├── DateUtil.java          // Date/time utilities
└── HashUtil.java          // Hashing and security utilities
```
## 📐 CLASS DIAGRAM (Simplified)
### The class structure follows a layered and dependency-driven design, where controllers delegate to services, services interact with DAOs, and DAOs communicate with the database.
### Dependency Flow:
```text
    MainApplication → MainMenu → Services → DAOs → DatabaseUtil → MySQL
```
## Interaction Flow:
```text
┌──────────────────────────────────────────────────────┐
│               RevConnect Application                 │
├──────────────────────────────────────────────────────┤
│  ┌──────────────┐    ┌──────────────┐                │
│  │ InputHandler │───▶│ OutputHandler│                │
│  └──────────────┘    └──────────────┘                │
│           │                    │                     │
│  ┌────────▼────────────────────▼──────────────────┐  │
│  │            Business Logic Layer                │  │
│  │  ┌──────────────┐  ┌──────────────┐            │  │
│  │  │ Authentication│  │ Content      │            │  │
│  │  │ Module        │  │ Management   │            │  │
│  │  └──────────────┘  └──────────────┘            │  │
│  │  ┌──────────────┐  ┌──────────────┐            │  │
│  │  │ Social       │  │ Notification │            │  │
│  │  │ Network      │  │ Module       │            │  │
│  │  └──────────────┘  └──────────────┘            │  │
│  └───────────────────────┬────────────────────────┘  │
│                          │                           │
│  ┌───────────────────────▼────────────────────────┐  │
│  │               Data Access Layer                │  │
│  │  ┌──────────────────────────────────────────┐  │  │
│  │  │ UserDAO | PostDAO | ConnectionDAO | ...  │  │  │
│  │  └──────────────────────────────────────────┘  │  │
│  └───────────────────────┬────────────────────────┘  │
│                          │                           │
└──────────────────────────│───────────────────────────┘
│
┌──────────────────────────▼──────────────────────────┐
│                 External Systems                    │
├─────────────────────────────────────────────────────┤
│  ┌──────────────┐        ┌──────────────────────┐   │
│  │  MySQL DB    │        │ File System (Logs)   │   │
│  └──────────────┘        └──────────────────────┘   │
└─────────────────────────────────────────────────────┘
```
## Deployment Setup:
```text
┌──────────────────────────────────────────────────┐
│           Development Environment                │
├──────────────────────────────────────────────────┤
│  ┌─────────┐    ┌─────────┐    ┌─────────┐       │
│  │ IntelliJ│───▶│  Maven  │───▶│   JVM   │       │ 
│  │  IDEA   │    │  Build  │    │ Runtime │       │
│  └─────────┘    └─────────┘    └─────────┘       │
│                      │                           │
│  ┌───────────────────▼────────────────────────┐  │
│  │         RevConnect Application (JAR)       │  │
│  └───────────────────┬────────────────────────┘  │
│                      │                           │
│  ┌───────────────────▼────────────────────────┐  │
│  │           MySQL Database (Local)           │  │
│  │     ┌───────────────────────────────────┐  │  │
│  │     │       revconnect_db               │  │  │
│  │     │   • users                         │  │  │
│  │     │   • posts                         │  │  │
│  │     │   • connections                   │  │  │
│  │     │   • notifications                 │  │  │
│  │     │   • profiles                      │  │  │
│  │     │   • comments                      │  │  │
│  │     │   • follows                       │  │  │
│  │     │   • likes                         │  │  │
│  │     └───────────────────────────────────┘  │  │
│  └────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────┘
```
## Security Layers Implementation:
```text
┌─────────────────────────────────────────────────┐
│              Security Architecture              │
├─────────────────────────────────────────────────┤
│                                                 │
│ 🔒 Layer 1: Input Validation                   │
│ • Email format validation                       │
│ • Strong password rules (min 8 chars, mix)      │
│ • Length & character checks                     │
│ • SQL injection prevention                      │
│ • XSS prevention                                │
│                                                 │
│ 🔑 Layer 2: Authentication                     │
│ • Password hashing (SHA-256 + Salt)             │
│ • Secure login flow with session tracking       │
│ • Account lockout after failed attempts         │
│ • Secure password reset with tokens             │
│ • Two-factor authentication (future)            │
│                                                 │
│ 🛡️ Layer 3: Authorization                      │
│ • User-specific data access control             │
│ • Ownership validation before CRUD operations   │
│ • Role-based permissions (PERSONAL/CREATOR/     │
│   BUSINESS user types)                          │
│ • Sensitive action verification                 │
│ • Privacy settings enforcement                  │
│                                                 │
│ 🔐 Layer 4: Data Protection                    │
│ • Database-level encryption                     │
│ • Sensitive data masking in logs                │
│ • Secure data transmission                      │
│ • Regular encrypted backups                     │
│ • Data retention and deletion policies          │
│                                                 │
│ 🧾 Layer 5: Auditing & Logging                 │
│ • Login attempt logging with IP tracking        │
│ • Error & exception tracking (Log4J)            │
│ • Security event monitoring                     │
│ • User activity audit trails                    │
│ • Compliance and reporting                      │
│                                                 │
└─────────────────────────────────────────────────┘
```