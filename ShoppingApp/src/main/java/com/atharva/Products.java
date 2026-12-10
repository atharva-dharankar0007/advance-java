package com.atharva;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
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

/**
 * Servlet implementation class Products
 */
@WebServlet("/Products")
public class Products extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	Connection connection=null;
	PreparedStatement psProducts=null;
	
	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
		
		try {
			
			ServletContext application=getServletContext();
			
			connection=(Connection) application.getAttribute("globalConnection");
			psProducts=connection.prepareStatement("select * from products where categoryId=?");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public void destroy()
	{
		try {
			
			if(psProducts!=null)
				psProducts.close();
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
    public Products() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ResultSet result=null;
		HttpSession session=request.getSession(false);
		
		if(session == null ||
				   session.getAttribute("userName") == null)
				{
				    response.sendRedirect("Login.html");
				    return;
				}
		
		try {
			String temp=request.getParameter("categoryId");
			int categoryId=Integer.parseInt(temp);
			
			psProducts.setInt(1,categoryId);
			
			result=psProducts.executeQuery();
			
			PrintWriter out=response.getWriter();
			
			out.println("<html>");
			out.println("<body>");
			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Desc</td>");
			out.println("<td>Price</td>");
			out.println("<td>Image</td>");
			out.println("</tr>");
			
			while (result.next())
			{
			    out.println("<tr>");
			    out.println("<td>" + result.getString(3) + "</td>");
			    out.println("<td>" + result.getString(4) + "</td>");
			    out.println("<td>" + result.getString(5) + "</td>");
			    out.println("<td><img src='Images/" + result.getString(6) +"' height='60px' width='60px'/></td>");
			    out.println("</tr>");
			}
			out.println("</table>");
			out.println("</body>");
			out.println("</html>");
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
