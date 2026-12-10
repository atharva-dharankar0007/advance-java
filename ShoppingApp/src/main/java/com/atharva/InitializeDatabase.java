package com.atharva;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

/**
 * Servlet implementation class InitializeDatabase
 */
@WebServlet(loadOnStartup=100,
urlPatterns={"/InitializeDatabase"})
public class InitializeDatabase extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		
		ServletContext application=getServletContext(); 
		
		try {
			String driver=application.getInitParameter("driverClass");
			String url=application.getInitParameter("url");
			String dbUser=application.getInitParameter("dbUser");
			String dbPassword=application.getInitParameter("dbPassword");
			
			Class.forName(driver);
			
			Connection connection=DriverManager.getConnection(url,dbUser,dbPassword);
			
			application.setAttribute("globalConnection", connection);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
