# Project_ServletMVCAuth

A login application implementing the **MVC (Model-View-Controller)** design pattern using Java Servlets. This project demonstrates proper separation of concerns with an HTML view, Servlet controller, and Java model class for authentication logic.

## Project Overview

This project teaches the fundamental MVC architecture pattern - one of the most important concepts when working with servlets and JSPs. The MVC pattern separates different aspects of the application, promoting code reusability and structured architecture.

### The TV Remote Analogy

The instructor uses a helpful analogy to explain MVC:
- **View** = The TV screen (what you see)
- **Controller** = The remote control (handles user input/requests)
- **Model** = The cable set-top box (processes and provides data)

When you press a button on your remote (Controller), it sends a request to the set-top box (Model) which processes it and returns the appropriate channel to display on your TV (View).

## MVC Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        MVC Pattern Flow                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│    ┌───────────┐         ┌────────────────┐        ┌──────────┐ │
│    │   VIEW    │ ──1──>  │  CONTROLLER    │ ──2──> │  MODEL   │ │
│    │  (HTML/   │         │   (Servlet)    │        │ (Java    │ │
│    │   JSP)    │ <──4──  │                │ <──3── │  Class)  │ │
│    └───────────┘         └────────────────┘        └──────────┘ │
│                                                                  │
│    1. User submits login form (username + password)             │
│    2. Servlet sends credentials to Model for validation         │
│    3. Model returns true/false after processing                 │
│    4. Servlet returns appropriate response to View              │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

## Key Concepts

### High Cohesion
In Java, **cohesion should be high** - each class should have a well-defined purpose:
- Database connection class → handles database connections only
- Login class → validates user credentials only
- Servlet → handles HTTP requests only

This makes code cleaner and more maintainable.

### Why POST Method?
The project uses the `doPost()` method instead of `doGet()` because:
- POST offers more security as parameters are hidden/encrypted
- For login applications, we don't want username/password visible in the URL

## Project Structure

```
Project_ServletMVCAuth/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── tutorial/
│       │           ├── controller/
│       │           │   └── HelloServlet.java      # Controller - handles requests
│       │           └── model/
│       │               └── AuthenticateUser.java  # Model - authentication logic
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml                        # Deployment descriptor
│           ├── index.html                         # View - login page
│           ├── success.html                       # Success page
│           └── error.html                         # Error page
├── pom.xml                                        # Maven configuration
├── README.md
├── USAGE.md
├── CHANGELOG.md
└── CLAUDE.md
```

## Components

### 1. View (HTML Pages)
- **index.html**: Login form with username and password fields
- **success.html**: Displayed on successful authentication
- **error.html**: Displayed on failed authentication

### 2. Controller (Servlet)
- **HelloServlet.java**:
  - Receives HTTP POST requests
  - Extracts username/password from request parameters
  - Delegates validation to Model
  - Returns appropriate response to View

### 3. Model (Java Class)
- **AuthenticateUser.java**:
  - Contains `checkLogin(username, password)` method
  - Returns boolean (true for valid credentials, false otherwise)
  - Encapsulates all authentication logic

## Technologies Used

- **Java 8+**
- **Java Servlet API 4.0**
- **Apache Tomcat 9.x** (recommended servlet container)
- **Maven** (build tool)
- **HTML5** (view layer)

## Prerequisites

- JDK 8 or higher
- Apache Tomcat 9.x or any Java EE compatible server
- Maven 3.x
- IDE (Eclipse, IntelliJ IDEA, or VS Code with Java extension)

## Quick Start

1. **Clone/Copy the project** to your workspace

2. **Build with Maven**:
   ```bash
   mvn clean package
   ```

3. **Deploy to Tomcat**:
   - Copy `target/ServletMVCAuth.war` to Tomcat's `webapps` directory
   - Or deploy via IDE

4. **Access the application**:
   ```
   http://localhost:8080/ServletMVCAuth/
   ```

5. **Test credentials**:
   - Username: `admin`
   - Password: `admin`

## Learning Objectives

After completing this project, you will understand:

1. **MVC Design Pattern** - Separating concerns into Model, View, and Controller
2. **High Cohesion** - Each class having a single, well-defined purpose
3. **Servlet as Controller** - How servlets act as intermediaries between views and models
4. **Request Parameter Handling** - Using `request.getParameter()` to retrieve form data
5. **POST vs GET** - When to use each HTTP method for security
6. **Boolean Method Returns** - Clean code practices with boolean return values

## Best Practices Demonstrated

### Avoid Redundant Boolean Comparisons
```java
// BAD - Don't do this
if (authUser.checkLogin(username, password) == true) { ... }

// GOOD - The method already returns boolean
if (authUser.checkLogin(username, password)) { ... }
```

### Separation of Concerns
- View: Only handles display
- Controller: Only handles request/response routing
- Model: Only handles business logic

## Next Steps

After mastering this project, you can:
1. Add database integration for user validation
2. Implement RequestDispatcher for page forwarding
3. Add session management
4. Use JSP instead of HTML for dynamic views

## License

Educational project for learning Java Servlets and MVC pattern.
