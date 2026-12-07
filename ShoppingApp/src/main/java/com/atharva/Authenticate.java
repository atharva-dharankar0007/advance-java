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
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Servlet implementation class Authenticate
 */
@WebServlet("/Authenticate")
public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Authenticate() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		
//		String userName=request.getParameter("userName");
//		String password=request.getParameter("password");
//		
//		PrintWriter out=response.getWriter();
//		
//		if(userName==null || password==null)
//			out.println("Authentication Failed");
//		if(userName.equals("cdac") && password.equals("cdac1234"))
//			out.println("You are Successfully authenticated");
//		else
//			out.println("Authentication failed");
		
		Connection connection=null;
		PreparedStatement psAuthenticate=null;
		ResultSet result=null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection=DriverManager.getConnection("jdbc:mysql://localhost/dac_aug","root","atharva");
			psAuthenticate=connection.prepareStatement("select * from users where userName=? and password=?");
			
			String userName=request.getParameter("userName");
			String password=request.getParameter("password");
			
			PrintWriter out=response.getWriter();
			
			if(userName==null || password==null)
			{
				out.println("Authentication Failed ");
				return;
			}
			psAuthenticate.setString(1, userName);
			psAuthenticate.setString(2, password);
			
			result=psAuthenticate.executeQuery();
			
			if(result.next())
				out.println("User Authenticated Successfully");
			else
				out.println("Not Authenticated");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally
		{
			try {
				if(result!=null)
					result.close();
				if(psAuthenticate!=null)
					psAuthenticate.close();
				if(connection!=null)
					connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
