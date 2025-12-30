# CLAUDE.md - AI Assistant Guide

## Project Overview

This is **Project_ServletMVCAuth**, a Java Servlet application demonstrating the MVC (Model-View-Controller) design pattern for a login/authentication system.

## Quick Context

- **Pattern**: MVC (Model-View-Controller)
- **Tech Stack**: Java Servlets, HTML, Maven
- **Purpose**: Educational project teaching MVC architecture
- **Valid Credentials**: username=`admin`, password=`admin`

## Architecture

```
MVC Components:
├── View (index.html)           → User interface/login form
├── Controller (HelloServlet)   → Request handling/routing
└── Model (AuthenticateUser)    → Business logic/validation
```

## Key Files

| File | Purpose | Package/Location |
|------|---------|------------------|
| `HelloServlet.java` | Controller - handles HTTP requests | `com.tutorial.controller` |
| `AuthenticateUser.java` | Model - authentication logic | `com.tutorial.model` |
| `index.html` | View - login form | `webapp/` |
| `web.xml` | Servlet configuration | `webapp/WEB-INF/` |

## Important Code Patterns

### Request Parameter Retrieval
```java
String username = request.getParameter("username");
String password = request.getParameter("password");
```
**Note**: Parameter names must match HTML form field `name` attributes exactly.

### Model Instantiation
```java
AuthenticateUser authUser = new AuthenticateUser();
if (authUser.checkLogin(username, password)) {
    // Valid login
}
```
**Note**: Don't use `== true` with boolean methods - the method already returns boolean.

### POST Method
The form uses `method="post"` for security. Only `doPost()` is implemented in the servlet.

## Common Modifications

### Adding Database Authentication
Replace the hardcoded check in `AuthenticateUser.checkLogin()`:
```java
// Instead of:
if (username.equals("admin") && password.equals("admin"))

// Use:
Connection conn = getConnection();
PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
ps.setString(1, username);
ps.setString(2, password);
return ps.executeQuery().next();
```

### Adding Page Redirection
In `HelloServlet.doPost()`:
```java
RequestDispatcher rd = request.getRequestDispatcher("success.html");
rd.forward(request, response);
```

### Adding More Users
Modify `AuthenticateUser.checkLogin()` to check multiple credentials or use a Map/database.

## Build & Deploy

```bash
# Build
mvn clean package

# Deploy (copy WAR to Tomcat)
cp target/ServletMVCAuth.war $CATALINA_HOME/webapps/

# Access
http://localhost:8080/ServletMVCAuth/
```

## Testing

| Scenario | Input | Expected Result |
|----------|-------|-----------------|
| Valid login | admin/admin | "Login Valid" |
| Wrong username | user/admin | "Invalid Login" |
| Wrong password | admin/wrong | "Invalid Login" |
| Empty fields | (empty)/(empty) | "Invalid Login" |

## Design Principles Applied

1. **High Cohesion**: Each class has a single, well-defined purpose
2. **Separation of Concerns**: View, Controller, and Model are independent
3. **Clean Boolean Usage**: No redundant `== true` comparisons

## Course Context

This project is from Lectures 14-16 of a Java Servlets course:
- Lecture 14: MVC theory and the TV remote analogy
- Lecture 15: Building the View and starting the Controller
- Lecture 16: Completing the Controller-Model connection

## Troubleshooting

| Issue | Cause | Solution |
|-------|-------|----------|
| 404 on submit | Wrong servlet mapping | Check web.xml url-pattern |
| Null parameters | GET vs POST mismatch | Use `method="post"` in form |
| Compilation error | Missing Servlet API | Add javax.servlet dependency to pom.xml |
