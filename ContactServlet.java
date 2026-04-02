import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContactServlet extends HttpServlet{
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        // Set encoding to support special characters
        request.setCharacterEncoding("UTF-8");

        // Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");

        // DEBUG print
        System.out.println("Form Data Received:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Message: " + message);

        // 2. Send back a response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            System.out.println("Trying to load JDBC Driver...");
            // Load JDBC driver (optional for newer JDBC, but safe to include)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC Driver Loaded");
        
            // Establish connection
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/portfolio_db", "username", "password"
            );
            System.out.println("Database Connected");
        
            // Prepare SQL insert
            String sql = "INSERT INTO contacts (name, email, message) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, message);
            System.out.println("PreparedStatement Created");
        
            // Execute
            stmt.executeUpdate();
            System.out.println("Data Inserted into DB");
        
            // Close resources
            stmt.close();
            conn.close();
            System.out.println("Connection Closed");
        
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p style='color:red;'>Oops! Something went wrong while saving your message.</p>");
            out.println("<pre style='color:white; background:black; padding:10px; border-radius:8px;'>" + e + "</pre>");
        }
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Thank You!</title>");
        out.println("<style>");
        out.println("body { background-color: black; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background:rgb(0, 0, 0); display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
        out.println(".thankyou-container { background: rgb(24, 24, 24); padding: 40px; border-radius: 12px; box-shadow: 0 0 20px rgba(0,255,255,0.1); text-align: center; }");
        out.println(".thankyou-container h2 { color: cyan; margin-bottom: 10px; }");
        out.println(".thankyou-container p { font-size: 18px; color: white; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='thankyou-container'>");
        out.println("<h2>Thank you, " + name + "!</h2>");
        out.println("<p>We've received your message:</p>");
        out.println("<p><i>“" + message + "”</i></p>");
        out.println("<p>We will reach out to you at <b>" + email + "</b> soon!</p>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Hello from ContactServlet!</h1>");
    }
}
