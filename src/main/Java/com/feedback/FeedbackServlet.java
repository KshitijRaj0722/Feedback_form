package com.feedback;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    // Database configuration - UPDATE THESE WITH YOUR DATABASE CREDENTIALS
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/feedback_db";
    private static final String JDBC_USERNAME = "emaple_user";
    private static final String JDBC_PASSWORD = "Kv@070322"; // Change this

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Serve the HTML form for GET requests
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("    <title>Feedback Form</title>");
        out.println("    <style>");
        out.println("        * { margin: 0; padding: 0; box-sizing: border-box; }");
        out.println("        body { font-family: Arial; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; padding: 20px; }");
        out.println("        .container { background: white; padding: 40px; border-radius: 10px; box-shadow: 0 15px 35px rgba(0,0,0,0.1); width: 100%; max-width: 500px; }");
        out.println("        h2 { text-align: center; color: #333; margin-bottom: 30px; }");
        out.println("        .form-group { margin-bottom: 20px; }");
        out.println("        label { display: block; margin-bottom: 5px; color: #555; font-weight: bold; }");
        out.println("        input, textarea { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; }");
        out.println("        textarea { height: 100px; }");
        out.println("        .submit-btn { width: 100%; background: #007bff; color: white; padding: 12px; border: none; border-radius: 5px; cursor: pointer; }");
        out.println("        .submit-btn:hover { background: #0056b3; }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='container'>");
        out.println("        <h2>Book Feedback Form</h2>");
        out.println("        <form method='post'>");
        out.println("            <div class='form-group'>");
        out.println("                <label>Your Name:</label>");
        out.println("                <input type='text' name='name' required>");
        out.println("            </div>");
        out.println("            <div class='form-group'>");
        out.println("                <label>Book Name:</label>");
        out.println("                <input type='text' name='bookName' required>");
        out.println("            </div>");
        out.println("            <div class='form-group'>");
        out.println("                <label>Feedback:</label>");
        out.println("                <textarea name='feedback' required></textarea>");
        out.println("            </div>");
        out.println("            <button type='submit' class='submit-btn'>Submit Feedback</button>");
        out.println("        </form>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get form parameters
        String name = request.getParameter("name");
        String bookName = request.getParameter("bookName");
        String feedbackText = request.getParameter("feedback");

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create database connection
            conn = DriverManager.getConnection(JDBC_URL, JDBC_USERNAME, JDBC_PASSWORD);

            // SQL insert statement
            String sql = "INSERT INTO feedback (name, book_name, feedback) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, bookName);
            pstmt.setString(3, feedbackText);

            // Execute insert
            int rowsAffected = pstmt.executeUpdate();

            // Success response
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <title>Feedback Saved</title>");
            out.println("    <style>");
            out.println("        body { font-family: Arial; text-align: center; padding: 50px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; }");
            out.println("        .container { background: white; padding: 40px; border-radius: 10px; color: #333; display: inline-block; }");
            out.println("        .success { color: #28a745; font-size: 24px; margin-bottom: 20px; }");
            out.println("        .btn { background: #007bff; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; display: inline-block; margin-top: 20px; }");
            out.println("    </style>");
            out.println("</head>");
            out.println("<body>");
            out.println("    <div class='container'>");
            out.println("        <div class='success'>✅ Feedback Saved Successfully!</div>");
            out.println("        <p><strong>Name:</strong> " + name + "</p>");
            out.println("        <p><strong>Book:</strong> " + bookName + "</p>");
            out.println("        <p><strong>Feedback:</strong> " + feedbackText + "</p>");
            out.println("        <a href='feedback' class='btn'>Submit Another Feedback</a>");
            out.println("    </div>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            // Error response
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Error</title></head>");
            out.println("<body>");
            out.println("<h2 style='color: red;'>Error: Failed to save feedback</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='feedback'>Try Again</a>");
            out.println("</body>");
            out.println("</html>");
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}