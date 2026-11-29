package com.mmust.registration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fname = request.getParameter("fname");
        String sname = request.getParameter("sname");
        String email = request.getParameter("email");

        String sql = "INSERT INTO dbo.Students (FirstName, Surname, Email) "
                   + "VALUES (?, ?, ?)";

        response.setContentType("text/html;charset=UTF-8");

        // Basic validation
        if (fname == null || sname == null || email == null
                || fname.trim().isEmpty()
                || sname.trim().isEmpty()
                || email.trim().isEmpty()) {

            response.getWriter().println("<h2>Registration failed</h2>");
            response.getWriter().println(
                    "<p>Please fill in all fields.</p>");
            response.getWriter().println(
                    "<a href='register.jsp'>Go back</a>");
            return;
        }

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, fname.trim());
            statement.setString(2, sname.trim());
            statement.setString(3, email.trim());

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                response.getWriter().println("<html>");
                response.getWriter().println("<head>");
                response.getWriter().println(
                        "<title>Registration</title>");
                response.getWriter().println("</head>");
                response.getWriter().println("<body>");
                response.getWriter().println(
                        "<h2>Registration Successful!</h2>");
                response.getWriter().println(
                        "<p>Your details have been saved to the database.</p>");
                response.getWriter().println(
                        "<a href='register.jsp'>Register another student</a>");
                response.getWriter().println("</body>");
                response.getWriter().println("</html>");
            }

        } catch (SQLException e) {

            response.getWriter().println("<html>");
            response.getWriter().println("<body>");
            response.getWriter().println(
                    "<h2>Registration Failed</h2>");

            if ("23000".equals(e.getSQLState())) {
                response.getWriter().println(
                        "<p>This email may already be registered.</p>");
            } else {
                response.getWriter().println(
                        "<p>A database error occurred while saving your registration.</p>");
            }

            response.getWriter().println(
                    "<a href='register.jsp'>Go back</a>");
            response.getWriter().println("</body>");
            response.getWriter().println("</html>");

            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
                request.getContextPath() + "/register.jsp");
    }
}