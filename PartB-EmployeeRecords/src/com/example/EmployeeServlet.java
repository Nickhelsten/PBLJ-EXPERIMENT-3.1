package com.example;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    private Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb", "root", "root");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String idParam = req.getParameter("empId");
        String showAll = req.getParameter("showAll");

        out.println("<html><body><h2>Employee Records</h2>");

        try (Connection con = connect()) {
            Statement st = con.createStatement();
            String query;
            if (showAll != null) query = "SELECT * FROM employee";
            else query = "SELECT * FROM employee WHERE EmpID=" + idParam;

            ResultSet rs = st.executeQuery(query);
            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" +
                            rs.getString("Name") + "</td><td>" +
                            rs.getDouble("Salary") + "</td></tr>");
            }
            out.println("</table>");
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
        out.println("</body></html>");
    }
}
