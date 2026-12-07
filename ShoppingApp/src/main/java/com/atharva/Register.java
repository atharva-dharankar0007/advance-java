
package com.atharva;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/Register")
public class Register extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        Connection connection = null;
        PreparedStatement psRegister = null;

        PrintWriter out = response.getWriter();
        out.println("<h2>Register Servlet Executed Successfully!</h2>");
        out.flush();
        
        String userName = request.getParameter("userName");
        String password = request.getParameter("password");

        try {

            if (userName == null || userName.trim().isEmpty()
                    || password == null || password.isEmpty()) {

                out.println("Please enter username and password");
                return;
            }

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost/dac_aug",
                    "root",
                    "atharva");

            psRegister = connection.prepareStatement(
                    "INSERT INTO users(userName, password) VALUES (?, ?)");

            psRegister.setString(1, userName);
            psRegister.setString(2, password);

            int rows = psRegister.executeUpdate();

            if (rows > 0) {
                out.println("<h2>Registration Successful!</h2>");
                out.println("<a href='Login.html'>Login Here</a>");
            } else {
                out.println("<h2>Registration Failed!</h2>");
            }

        } catch (ClassNotFoundException e) {

            e.printStackTrace();

        } catch (SQLException e) {

            e.printStackTrace();

            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {
                out.println("Username already exists!");
            } else {
                out.println("Database error occurred!");
            }

        } finally {

            try {
                if (psRegister != null)
                    psRegister.close();

                if (connection != null)
                    connection.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
