package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/Display")
public class DisplayAll extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/library_management";
			String user = "root";
			String password = "root";

			Connection connection = DriverManager.getConnection(url, user, password);
			String query = "SELECT * FROM book";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				do {
					int book_id = resultSet.getInt("id");
					String book_name = resultSet.getString("title");
					int book_cost = resultSet.getInt("price");
					String book_language = resultSet.getString("language");

					String result = "Book[ Id : " + book_id + " ,Name : " + book_name 
							+ " ,Cost : " + book_cost + " ,language : " + book_language + "]";
//					out.println(
//							"<h4>" + result + "<a href='delete?id=" + book_id + "'><button>Delete</button></a> </h4>");
					out.println(
							"<h4>" + result + "</h4>");
//				out.print("<form action='delete' method='get'>"
//						+ "<input type='hidden' value="+book_id+" name='id'>"
//				+ "<button>Delete</button></form>");
//				out.println("<form action='update' method='get'>"
//						+ "<input type='hidden' value="+book_id+" name='id'>"
//				+ "<button>Update</button></form>");
					out.println("<a href=delete?id="+book_id+"><button>Delete</button></a>");
				    out.println("<a href=update?id="+book_id+"><button>Update</button></a>");
				} while (resultSet.next());
			} else {
				out.println("<h1> Books Are not available at the movement try again later</h1>");
			}

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		out.println("</body>");
		out.println("</html>");
	}


}
