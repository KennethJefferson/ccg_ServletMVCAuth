# Usage Guide - Project_ServletMVCAuth

## Getting Started

This guide walks you through setting up and using the MVC Authentication application.

## Setup Instructions

### Option 1: Using Maven Command Line

1. **Navigate to project directory**:
   ```bash
   cd Project_ServletMVCAuth
   ```

2. **Build the project**:
   ```bash
   mvn clean package
   ```

3. **Deploy to Tomcat**:
   ```bash
   cp target/ServletMVCAuth.war $CATALINA_HOME/webapps/
   ```

4. **Start Tomcat**:
   ```bash
   $CATALINA_HOME/bin/startup.sh    # Linux/Mac
   $CATALINA_HOME\bin\startup.bat   # Windows
   ```

### Option 2: Using Eclipse IDE

1. **Import Project**:
   - File → Import → Maven → Existing Maven Projects
   - Browse to project directory
   - Click Finish

2. **Add to Server**:
   - Right-click project → Run As → Run on Server
   - Select your Tomcat server
   - Click Finish

### Option 3: Using IntelliJ IDEA

1. **Open Project**:
   - File → Open → Select project directory

2. **Configure Tomcat**:
   - Run → Edit Configurations → Add New → Tomcat Server → Local
   - Configure Tomcat installation path
   - In Deployment tab, add the artifact

3. **Run**:
   - Click the green Run button

## Application Flow

### Step 1: Access Login Page

Open your browser and navigate to:
```
http://localhost:8080/ServletMVCAuth/
```

You will see the login form with:
- Username text field
- Password field (masked input)
- Login button

### Step 2: Enter Credentials

**Valid Credentials**:
- Username: `admin`
- Password: `admin`

**Invalid Credentials**:
- Any other combination will fail authentication

### Step 3: View Result

**On successful login**:
- Message: "Login Valid" (or redirected to success.html)

**On failed login**:
- Message: "Invalid Login" (or redirected to error.html)

## Understanding the MVC Flow

### Request Flow Diagram

```
User Action                     MVC Component          Description
─────────────────────────────────────────────────────────────────────
1. Opens login page       →     VIEW (index.html)     Display login form
2. Enters credentials     →     VIEW (index.html)     User input captured
3. Clicks Login          →     CONTROLLER (Servlet)   Form submitted via POST
4. Validate credentials  →     MODEL (AuthUser)       Business logic executed
5. Return boolean        →     CONTROLLER (Servlet)   Result received
6. Display result        →     VIEW (response)        User sees outcome
```

### HTTP Request Details

**Request Method**: POST (for security)
```
POST /ServletMVCAuth/HelloServlet HTTP/1.1
Content-Type: application/x-www-form-urlencoded

username=admin&password=admin
```

**Response**: HTML content with login result

## Code Walkthrough

### View (index.html)

```html
<form action="HelloServlet" method="post">
    <input type="text" name="username">      <!-- Parameter name: username -->
    <input type="password" name="password">   <!-- Parameter name: password -->
    <input type="submit" value="Login">
</form>
```

**Key Points**:
- `action="HelloServlet"` - Sends request to mapped servlet
- `method="post"` - Uses POST for security (hides parameters)
- `name="username"` - This name is used in `request.getParameter("username")`

### Controller (HelloServlet.java)

```java
protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    // 1. Get parameters from request
    String username = request.getParameter("username");
    String password = request.getParameter("password");

    // 2. Create model and delegate validation
    AuthenticateUser authUser = new AuthenticateUser();

    // 3. Check login and respond accordingly
    if (authUser.checkLogin(username, password)) {
        // Valid login
    } else {
        // Invalid login
    }
}
```

**Key Points**:
- Uses `doPost()` not `doGet()` for security
- Parameter names must match HTML form field names
- Delegates business logic to Model class

### Model (AuthenticateUser.java)

```java
public boolean checkLogin(String username, String password) {
    if (username.equals("admin") && password.equals("admin")) {
        return true;
    }
    return false;
}
```

**Key Points**:
- Single responsibility: only validates credentials
- Returns boolean (no HTTP concerns)
- Can be easily extended to use database

## Testing Scenarios

### Scenario 1: Valid Login
```
Input:  username=admin, password=admin
Output: "Login Valid"
Flow:   View → Controller → Model(returns true) → Controller → View
```

### Scenario 2: Invalid Username
```
Input:  username=user, password=admin
Output: "Invalid Login"
Flow:   View → Controller → Model(returns false) → Controller → View
```

### Scenario 3: Invalid Password
```
Input:  username=admin, password=wrong
Output: "Invalid Login"
Flow:   View → Controller → Model(returns false) → Controller → View
```

### Scenario 4: Empty Fields
```
Input:  username="", password=""
Output: "Invalid Login"
Flow:   View → Controller → Model(returns false) → Controller → View
```

## Common Issues & Solutions

### Issue 1: 404 Error on Submit
**Cause**: Servlet mapping not found
**Solution**:
- Check `web.xml` has correct URL pattern
- Ensure servlet class path is correct

### Issue 2: Parameters are Null
**Cause**: Form method is GET but servlet uses doPost
**Solution**:
- Change form method to `post`
- Or implement both doGet and doPost

### Issue 3: Form Resubmission Warning
**Cause**: Using POST method (expected behavior)
**Solution**:
- This is normal security feature
- Consider implementing POST-REDIRECT-GET pattern

## Extending the Project

### Adding Database Authentication

Replace hardcoded credentials with database lookup:

```java
public boolean checkLogin(String username, String password) {
    Connection conn = DatabaseConnection.getConnection();
    PreparedStatement ps = conn.prepareStatement(
        "SELECT * FROM users WHERE username=? AND password=?"
    );
    ps.setString(1, username);
    ps.setString(2, password);
    ResultSet rs = ps.executeQuery();
    return rs.next();  // true if user found
}
```

### Adding Page Redirection

Use RequestDispatcher for clean page navigation:

```java
if (authUser.checkLogin(username, password)) {
    RequestDispatcher rd = request.getRequestDispatcher("success.html");
    rd.forward(request, response);
} else {
    RequestDispatcher rd = request.getRequestDispatcher("error.html");
    rd.forward(request, response);
}
```

## Verification Checklist

- [ ] Login page loads at `http://localhost:8080/ServletMVCAuth/`
- [ ] Form shows username and password fields
- [ ] Valid credentials (admin/admin) show success message
- [ ] Invalid credentials show error message
- [ ] No parameters visible in URL (POST method working)
- [ ] Refresh doesn't auto-resubmit (expected warning dialog)
