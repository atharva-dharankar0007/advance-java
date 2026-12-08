package com.atharva;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;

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

public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	Connection connection=null;
	PreparedStatement psAuthenticate=null;
	
	public void init(ServletConfig config) throws ServletException {
	    super.init(config);

	    try {
	        ServletContext application = getServletContext();

	        String driver = application.getInitParameter("driverClass");
	        String url = application.getInitParameter("url");
	        String dbUser = application.getInitParameter("dbUser");
	        String dbPassword = application.getInitParameter("dbPassword");

	        Class.forName(driver);

	        connection = DriverManager.getConnection(url, dbUser, dbPassword);

	        // Store connection for other servlets
	        application.setAttribute("globalConnection", connection);

	        psAuthenticate = connection.prepareStatement(
	            "select * from users where userName=? and password=?"
	        );

	    } catch (ClassNotFoundException | SQLException e) {
	        throw new ServletException("Database initialization failed", e);
	    }
	}
	
	
	public void destroy()
	{
		try {
			
			if(psAuthenticate!=null)
				psAuthenticate.close();
			if(connection!=null)
				connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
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
		
		
				
		ResultSet result=null;
//		
		try {
			psAuthenticate.clearParameters();
			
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
				response.sendRedirect("Category");
			else
				out.println("Not Authenticated");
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
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
		
	}

}
