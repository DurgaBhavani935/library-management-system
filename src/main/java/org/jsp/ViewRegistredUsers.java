package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/viewregistredusers")
public class ViewRegistredUsers extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/library_management";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Registered Users</title></head>");
        out.println("<body>");
        out.println("<h2>Registered Users</h2>");
        out.println("<table border='1'>");
        out.println("<tr>");
        out.println("<th>Email</th>");
        out.println("<th>Password</th>");
        out.println("<th>Mobilenumber</th>");
        out.println("<th>Name</th>");
        out.println("</tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "SELECT * FROM hr";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean cond = false;

            while (rs.next()) {
                cond = true;
                String email = rs.getString("email");
                String password=rs.getString("password");
                Long phone = rs.getLong("number");
                String name = rs.getString("name");

                out.println("<tr>");
                out.println("<td>" + email + "</td>");
                out.println("<td>" + password + "</td>");
                out.println("<td>" + phone + "</td>");
                out.println("<td>" + name + "</td>");
                out.println("</tr>");
            }

            if (!cond) {
                out.println("<tr><td colspan='5'>No Users Found</td></tr>");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<tr><td colspan='5'>Error Occurred</td></tr>");
            e.printStackTrace();
        }

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }

}
