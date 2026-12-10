package com.atharva;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.atharva.dao.UserDao;
import com.atharva.dao.UserDaoImpl;

/**
 * Servlet implementation class Authenticate
 */

public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	UserDao userDao;
	
	public void init(ServletConfig config) throws ServletException {
	    super.init(config);
	    userDao= new UserDaoImpl(getServletContext());
	  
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
		
			String userName=request.getParameter("userName");
			String password=request.getParameter("password");
			
			PrintWriter out=response.getWriter();
			
			if(userName==null || password==null)
			{
				out.println("Authentication Failed ");
				return;
			}
			
			if(userDao.validateUser(userName,password))
			{
				HttpSession session=request.getSession();
				session.setAttribute("userName", userName);
				
				response.sendRedirect("Category");
			}
			else
			{
				out.println("Authentication failed");
			}
			
		
	}

}
