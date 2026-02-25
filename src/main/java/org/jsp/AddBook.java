package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/addbook")
public class AddBook extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String title=req.getParameter("title");
		String price=req.getParameter("price");
		String language=req.getParameter("language");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management","root","root");
			PreparedStatement ps=connection.prepareStatement("INSERT into book values (?,?,?,?)");
		
			ps.setInt(1, id);
			ps.setString(2, title);
			ps.setString(3, price);
			ps.setString(4, language);
		
			
			int result=ps.executeUpdate();
			PrintWriter out=resp.getWriter();
			if(result==1) {
				RequestDispatcher dispatcher=req.getRequestDispatcher("AddBook.html");
				dispatcher.include(req, resp);
			
			}
			else {
				out.println("<h1>SignUp Unsuccessful...</h1>");
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}


}
