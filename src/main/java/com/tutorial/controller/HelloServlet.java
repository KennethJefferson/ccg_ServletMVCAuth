package com.tutorial.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tutorial.model.AuthenticateUser;

/**
 * HelloServlet - Controller Class for MVC Authentication
 *
 * This class represents the CONTROLLER in the MVC pattern.
 * It acts as an intermediary between the View (HTML pages) and Model (AuthenticateUser).
 *
 * Controller Responsibilities:
 * 1. Accept requests from the View (login form)
 * 2. Extract parameters from the request (username, password)
 * 3. Delegate business logic to the Model (AuthenticateUser.checkLogin)
 * 4. Return appropriate response to the View
 *
 * Why POST instead of GET?
 * - POST offers more security as parameters are hidden/encrypted
 * - For login applications, we don't want username/password visible in URL
 * - GET would show: /HelloServlet?username=admin&password=admin (BAD!)
 *
 * @author Course Tutorial
 * @version 1.0
 */
@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Default constructor.
     */
    public HelloServlet() {
        super();
    }

    /**
     * Handles GET requests.
     *
     * We don't implement login logic here because:
     * - GET parameters are visible in URL (security risk)
     * - Login should always use POST method
     *
     * This method redirects to the login page if accessed directly.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to login page if accessed via GET
        response.sendRedirect("index.html");
    }

    /**
     * Handles POST requests - Main authentication logic.
     *
     * This is where the MVC magic happens:
     *
     * FLOW:
     * 1. VIEW (index.html) sends username & password via POST
     * 2. CONTROLLER (this servlet) receives the request
     * 3. CONTROLLER extracts parameters from request
     * 4. CONTROLLER creates MODEL instance and calls checkLogin()
     * 5. MODEL (AuthenticateUser) validates credentials, returns boolean
     * 6. CONTROLLER receives result and prepares response
     * 7. CONTROLLER sends response back to VIEW
     *
     * @param request  The HTTP request containing form parameters
     * @param response The HTTP response to send back
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type
        response.setContentType("text/html;charset=UTF-8");

        // ========================================
        // STEP 1: Get parameters from the request
        // ========================================
        // The parameter names ("username", "password") must match
        // the 'name' attributes in the HTML form input fields
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // ========================================
        // STEP 2: Create Model instance
        // ========================================
        // The Model handles all business logic (authentication)
        // The Controller should NOT contain validation logic
        AuthenticateUser authUser = new AuthenticateUser();

        // Alternative: Can also be done inline without variable
        // new AuthenticateUser().checkLogin(username, password)

        // ========================================
        // STEP 3: Delegate to Model and get result
        // ========================================
        // IMPORTANT: Don't use (authUser.checkLogin(...) == true)
        // The method already returns boolean, no comparison needed!
        // This is a clean coding practice emphasized in the course.

        // Get PrintWriter for response output
        PrintWriter out = response.getWriter();

        if (authUser.checkLogin(username, password)) {
            // ========================================
            // STEP 4a: Valid Login - Success Response
            // ========================================

            // Option 1: Direct output (simple approach)
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #e8f5e9; }");
            out.println(".success { color: #2e7d32; font-size: 24px; padding: 20px; ");
            out.println("background-color: #c8e6c9; border-radius: 8px; display: inline-block; }");
            out.println("a { color: #1565c0; text-decoration: none; margin-top: 20px; display: inline-block; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='success'>&#10003; Login Valid</div>");
            out.println("<p>Welcome, " + username + "!</p>");
            out.println("<a href='index.html'>Logout</a>");
            out.println("</body>");
            out.println("</html>");

            // Option 2: Forward to success page (uncomment to use)
            // RequestDispatcher rd = request.getRequestDispatcher("success.html");
            // rd.forward(request, response);

        } else {
            // ========================================
            // STEP 4b: Invalid Login - Error Response
            // ========================================

            // Option 1: Direct output (simple approach)
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #ffebee; }");
            out.println(".error { color: #c62828; font-size: 24px; padding: 20px; ");
            out.println("background-color: #ffcdd2; border-radius: 8px; display: inline-block; }");
            out.println("a { color: #1565c0; text-decoration: none; margin-top: 20px; display: inline-block; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='error'>&#10007; Invalid Login</div>");
            out.println("<p>The username or password you entered is incorrect.</p>");
            out.println("<a href='index.html'>Try Again</a>");
            out.println("</body>");
            out.println("</html>");

            // Option 2: Forward to error page (uncomment to use)
            // RequestDispatcher rd = request.getRequestDispatcher("error.html");
            // rd.forward(request, response);
        }
    }
}
