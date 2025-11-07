package com.example;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String sid = req.getParameter("sid");
        String date = req.getParameter("date");
        String status = req.getParameter("status");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/attendance_db", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance(StudentID, Date, Status) VALUES (?, ?, ?)");
            ps.setString(1, sid);
            ps.setString(2, date);
            ps.setString(3, status);
            ps.executeUpdate();
            con.close();

            out.println("<h3>Attendance saved successfully!</h3>");
            out.println("<a href='attendance.jsp'>Add Another</a>");
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
