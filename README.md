# 1.RevConnect - Social Networking Console Application
### 📝 Application Overview

RevConnect is a feature-rich social networking console application built with Java and Oracle Database. It enables users to connect, share content, and interact in a secure environment. The application implements modern social media features including user profiles, posts, comments, likes, follows, connection requests, real-time notifications, and business-specific features.

### ⚙️ Core Functional Features
#### 👤 User Management
- Create an account with secure authentication
- User login/logout with session management
- Profile creation and management
- Privacy settings (Public/Private profiles)
- User types: Personal, Creator, Business
- Password reset with security questions

#### 📱 Social Features
- Post Creation: Create text posts with hashtags and content sharing
- Content Interaction: Like and comment on posts
- Social Connections: Send/accept/reject connection requests
- Follow System: Follow/unfollow other users
- Timeline View: Personalized feed (connections + following)
- Post Sharing: Share posts with comments

#### 🔔 Notification System
- Real-time notifications for social interactions
- Notification types: Likes, Comments, Follows, Connection requests
- Read/unread status tracking
- Mark all as read functionality

#### 🏢 Business Features
- Business profile management with contact info
- Business hours scheduling (for BUSINESS user type)
- External links for creators and businesses
- Post analytics (likes, comments, shares)
- Post pinning for featured content

#### 🔍 Search & Discovery
- Search users by username or email
- View user profiles with privacy controls
- View connections and followers
- Search posts by hashtags
- Trending hashtags discovery

### ✅ Standard Functional Scope
#### Registered users can:
- Create and manage their profile
- Post content with hashtags
- Interact with other users' content (like, comment)
- Manage social connections
- Send and respond to connection requests
- Follow/unfollow other users
- Receive and manage notifications
- Control privacy settings
- Change password securely

#### Business/Creator users additionally can:
- Set business hours (BUSINESS only)
- Add external links (portfolio, social media)
- View post analytics
- Pin/unpin posts
- Set contact information

### 💻 Environment / Technologies
- **Programming Language**: Java 11+
- **Database**: Oracle Database 19c/21c
- **Database Connectivity**: Oracle JDBC Driver
- **Build Tool**: Maven
- **Logging**: Log4J 2.x
- **Testing**: JUnit 5
- **Version Control**: Git
- **IDE**: IntelliJ IDEA (recommended)

### 🚀 Getting Started
#### Prerequisites
- Java Development Kit (JDK) 11 or higher
- Oracle Database 19c or higher (with ORCL SID)
- Maven 3.6 or higher
- Git (for version control)

#### Installation Steps
1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/revconnect.git
   cd revconnect
   ```
## 2.Set up the Oracle Database:
# Connect to Oracle as SYSTEM user
### sqlplus system/Prudhvi@2003@localhost:1521/orcl
```text
-- Create the database schema (run schema.sql)
@src/main/resources/schema.sql

-- Or manually create tables using:
CREATE USER revconnect IDENTIFIED BY password;
GRANT CONNECT, RESOURCE TO revconnect;
-- Then run the CREATE TABLE statements from schema.sql
```
## 3.Configure database connection:
### Edit DBConnection.java in src/main/java/com/revconnect/util/:
```text
private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
private static final String USER = "system";
private static final String PASSWORD = "YourOraclePassword";
```
## 4.Configure logging:
### Ensure log4j2.xml is in src/main/resources/ with proper configuration.
## 5.Build the project:
```text

mvn clean compile
```
## 6.Run the application:
### Using Maven
```text
mvn exec:java -Dexec.mainClass="com.revconnect.main.MainApp"
```
### Or after building JAR
```text
mvn package
java -jar target/RevConnectApp.jar
```
## 7.Run tests:
```text
mvn test
```
# 📂 Project Structure
```text
RevConnectApp/
├── src/main/java/
│   ├── com/revconnect/
│   │   └── main/
│   │       └── MainApp.java          # Main application entry point
│   │
│   ├── com/revconnect/dao/           # Data Access Objects
│   │   ├── BusinessHourDAO.java     # Business hours management
│   │   ├── CommentDAO.java          # Comment CRUD operations
│   │   ├── ConnectionDAO.java       # Connection request management
│   │   ├── FollowDAO.java           # Follow relationship operations
│   │   ├── HashtagDAO.java          # Hashtag operations
│   │   ├── LikeDAO.java             # Like/unlike operations
│   │   ├── NotificationDAO.java     # Notification storage/retrieval
│   │   ├── PostDAO.java             # Post CRUD operations
│   │   ├── ProfileDAO.java          # Profile management operations
│   │   └── UserDAO.java             # User authentication and data
│   │
│   ├── com/revconnect/model/        # Entity Models
│   │   ├── BusinessHour.java       # Business hours model
│   │   ├── BusinessProfile.java    # Business profile specialization
│   │   ├── Comment.java            # Comment entity
│   │   ├── CreatorProfile.java     # Creator profile specialization
│   │   ├── Post.java               # Post entity with sharing
│   │   ├── PostAnalytics.java      # Post analytics model
│   │   ├── Profile.java            # Profile entity
│   │   ├── User.java               # User entity
│   │   └── UserType.java           # User type enumeration
│   │
│   ├── com/revconnect/service/      # Business Services
│   │   ├── BusinessHourService.java # Business hours logic
│   │   ├── CommentService.java     # Comment business logic
│   │   ├── ConnectionService.java  # Connection management logic
│   │   ├── FollowService.java      # Follow relationship logic
│   │   ├── HashtagService.java     # Hashtag extraction logic
│   │   ├── LikeService.java        # Like/unlike business logic
│   │   ├── NotificationService.java # Notification generation logic
│   │   ├── PostService.java        # Post business logic
│   │   ├── ProfileService.java     # Profile management logic
│   │   └── UserService.java        # User authentication logic
│   │
│   └── com/revconnect/util/         # Utilities
│       └── DBConnection.java       # Oracle database connection
│
├── src/test/java/                   # Test classes
│   ├── com/revconnect/dao/
│   │   ├── CommentDAOTest.java
│   │   ├── PostDAOTest.java
│   │   ├── ProfileDAOTest.java
│   │   └── UserDAOTest.java
│   ├── com/revconnect/integration/
│   │   └── DatabaseTest.java
│   ├── com/revconnect/service/
│   │   └── UserServiceTest.java
│   └── com/revconnect/test/
│       └── TestConnection.java
│
├── src/main/resources/
│   ├── application.properties       # Configuration
│   └── log4j2.xml                  # Log4J2 configuration
│
├── target/                          # Maven build output
├── pom.xml                         # Maven configuration
├── README.md                       # This file
├── ERD_PUML.md                     # Entity Relationship Diagram
└── .gitignore                      # Git ignore rules
```

## 🗄️ Database Schema
Core Tables:
users - User authentication and basic info

user_profile - Extended user profile information

business_hours - Business operating hours (for BUSINESS users)

posts - User-generated content with sharing capabilities

post_comments - Comments on posts

post_likes - Post likes

follows - Follow relationships

connections - Connection requests with status

notifications - System notifications

hashtags - Hashtag definitions

post_hashtags - Post-hashtag mapping (junction table)

## Key Relationships:
User 1:1 Profile - Each user has one profile

User 1:N Posts - Users create multiple posts

Post 1:N Comments - Posts receive multiple comments

User M:N Follows - Users follow multiple users

User M:N Connections - Users connect with multiple users

Post M:N Likes - Posts liked by multiple users

Post M:N Hashtags - Posts can have multiple hashtags

Profile 1:N BusinessHours - Business profiles have multiple hours

## 🔐 Security Implementation
Authentication Security:
Secure login with username/password validation

Account lockout protection after failed attempts

Password reset with security questions

Session management for logged-in users

## Data Protection:
SQL injection prevention using PreparedStatement

Input validation and sanitization

Secure database connections

Parameterized queries throughout

## Privacy Controls:
User privacy settings (Public/Private profiles)

Profile visibility controls

Connection-based access to private profiles

Ownership validation for data modifications
## 🧪 Testing
### Run all tests
```text
mvn test
```
## Run specific test class
```text
mvn test -Dtest=UserServiceTest
```
## Generate test coverage report
```text
mvn jacoco:report
```
## Test Coverage
Unit tests for all service classes

Integration tests for DAO layer

Database transaction tests

Boundary condition tests

## 📊 Performance Considerations
### Database Optimization
Proper indexing on frequently queried columns

Connection pooling for database access

Efficient query design

Caching strategies for frequently accessed data

## Application Performance
Efficient algorithm design

Memory management best practices

Thread-safe operations

Resource cleanup and management

## 🐛 Troubleshooting
Common Issues:
Database Connection Failed

Verify MySQL service is running

Check database credentials in application.properties

Ensure database schema is created

## Build Failures
Clean Maven cache: mvn clean

Update dependencies: mvn clean install -U

Check Java version compatibility

Application Crashes

Check log files in logs/ directory

Verify database connectivity

Check memory allocation

## Logs:
Application logs: logs/revconnect-app.log

Error logs: logs/revconnect-error.log

Database logs: logs/revconnect-db.log

## 📈 Future Enhancements
Planned Features:
Direct Messaging - Private chat between users

Groups - User groups and communities

Media Uploads - Image and file sharing

Advanced Search - Enhanced search capabilities

Analytics Dashboard - User activity analytics

Mobile App - Cross-platform mobile application

## Technical Improvements:
Microservices Architecture - Scalable service decomposition

Redis Caching - Performance optimization

### Elasticsearch Integration - Advanced search capabilities

Docker Containerization - Easy deployment

CI/CD Pipeline - Automated testing and deployment

## 🤝 Contributing
We welcome contributions! Please follow these steps:

Fork the repository

Create a feature branch: git checkout -b feature/YourFeature

Commit your changes: git commit -m 'Add YourFeature'

Push to the branch: git push origin feature/YourFeature

Open a Pull Request