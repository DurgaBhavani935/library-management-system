package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/login")
public class Login  extends HttpServlet {
	public void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String name=req.getParameter("name");
		PrintWriter out=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
			PreparedStatement ps=connection.prepareStatement("SELECT * FROM hr where email=?");
			ps.setString(1, email);
			ResultSet set=ps.executeQuery();
			
			if(set.next()) {
				String dbpassword=set.getString("password");
				
				if(dbpassword.equals(password)) {
//					RequestDispatcher dispatcher=req.getRequestDispatcher("HomePage");//navigate to homepage
//					dispatcher.forward(req,resp);
//					out.println("login successfull");
					HttpSession session = req.getSession();//Store user data in session
					session.setAttribute("name", name);
					session.setAttribute("password", password);
					session.setAttribute("email", email);
					long number = set.getLong("number");
					session.setAttribute("number", number);

					resp.sendRedirect("HomePage?name="+name);//Sends user to another page
               		}
				else {
					//throw new RuntimeException("Password invalid");
					RequestDispatcher dispatcher=req.getRequestDispatcher("Login.html");//naviagete to login page
					out.println("<h1>Invalid Password</h1>");
					dispatcher.include(req, resp);
				    }
			}
			else {
				//throw new RuntimeException("user not found with this email : "+email);
				RequestDispatcher dispatcher=req.getRequestDispatcher("Login.html");
				out.println("<h1>Invalid Email</h1>");
				dispatcher.include(req, resp);//req sends and recives
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
