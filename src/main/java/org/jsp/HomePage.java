package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/HomePage")
public class HomePage extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
		 doGet(req, resp);
}
protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException, IOException {
PrintWriter out=resp.getWriter();
HttpSession session=req.getSession();
String name =(String) session.getAttribute("name");
//String name=req.getParameter("name");
out.println("<h1>Hi..."+name+"</h1>");
out.println("<h1 style=color:red> Home Page...</h1>"); 
out.println("<a href=AddBook.html><button>Add Book</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href=RemoveBook.html><button>Remove Book By Id</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href=UpdateBook.html><button>Update Book By Id</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href=DisplayBook.html><button>Display Book By Id</button></a>");
out.println("<br>");
out.println("<br>");
out.print("<a href='profile'><button>Profile</button></h1>");
out.println("<br>");
out.println("<br>");
out.println("<a href='logout'><button>LogOut</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href='totalBooks'><button>TotalBooks</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href='viewregistredusers'><button>ViewRegistredUsers</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<a href=RemoveUser.html><button>Remove User By Email</button></a>");
out.println("<br>");
out.println("<br>");
out.println("<form action='Display' method='get'>");
out.println("<input type='submit' value='DisplayAll'>");
out.println("</form>");




}

}
