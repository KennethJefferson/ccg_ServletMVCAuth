package com.tutorial.model;

/**
 * AuthenticateUser - Model Class for MVC Authentication
 *
 * This class represents the MODEL in the MVC pattern.
 * It contains the business logic for user authentication.
 *
 * Key Principle: HIGH COHESION
 * - This class has a single, well-defined purpose: validate user credentials
 * - It does NOT handle HTTP requests (that's the Controller's job)
 * - It does NOT generate HTML output (that's the View's job)
 *
 * In a real application, this class would:
 * - Connect to a database
 * - Query the users table
 * - Compare hashed passwords
 * - Return the validation result
 *
 * @author Course Tutorial
 * @version 1.0
 */
public class AuthenticateUser {

    /**
     * Validates user credentials.
     *
     * This method checks if the provided username and password are valid.
     * Currently uses hardcoded values for demonstration purposes.
     *
     * In a production application, you would:
     * 1. Get a database connection
     * 2. Query: SELECT * FROM users WHERE username=? AND password=?
     * 3. Return true if a matching record is found
     *
     * @param username The username entered by the user
     * @param password The password entered by the user
     * @return true if credentials are valid, false otherwise
     */
    public boolean checkLogin(String username, String password) {
        // Validate input parameters
        if (username == null || password == null) {
            return false;
        }

        // Check against valid credentials
        // In production: Replace with database lookup
        if (username.equals("admin") && password.equals("admin")) {
            return true;
        }

        return false;
    }

    /**
     * Alternative method demonstrating database-ready structure.
     *
     * This method shows how you would structure the code for database validation.
     * The actual database code is commented out for simplicity.
     *
     * @param username The username to validate
     * @param password The password to validate
     * @return true if valid, false otherwise
     */
    public boolean checkLoginWithDatabase(String username, String password) {
        /*
         * Database validation would look like this:
         *
         * Connection conn = null;
         * PreparedStatement ps = null;
         * ResultSet rs = null;
         *
         * try {
         *     // Get database connection
         *     conn = DatabaseConnection.getConnection();
         *
         *     // Prepare statement to prevent SQL injection
         *     String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
         *     ps = conn.prepareStatement(sql);
         *     ps.setString(1, username);
         *     ps.setString(2, password);  // In production: use password hashing!
         *
         *     // Execute query
         *     rs = ps.executeQuery();
         *
         *     // If a row is returned, credentials are valid
         *     return rs.next();
         *
         * } catch (SQLException e) {
         *     e.printStackTrace();
         *     return false;
         * } finally {
         *     // Close resources
         *     if (rs != null) try { rs.close(); } catch (SQLException e) {}
         *     if (ps != null) try { ps.close(); } catch (SQLException e) {}
         *     if (conn != null) try { conn.close(); } catch (SQLException e) {}
         * }
         */

        // For now, delegate to the simple check
        return checkLogin(username, password);
    }
}
