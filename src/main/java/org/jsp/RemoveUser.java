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
@WebServlet("/removeuser")
public class RemoveUser extends  HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");  

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_management","root","root");

            PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM hr WHERE email=?");

            ps.setString(1, email);

            int result = ps.executeUpdate();

           
            if(result==1) {
	    		RequestDispatcher dispatcher=req.getRequestDispatcher("/HomePage");
	    		dispatcher.forward(req, resp);
	    	}
	    	
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
	}


    
}
