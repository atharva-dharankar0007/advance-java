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
 * Servlet implementation class Category
 */

public class Category extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	Connection connection=null;
	PreparedStatement psCategory=null;
	
	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
		
		try {
			ServletContext application=getServletContext();
			
			connection=(Connection)application.getAttribute("globalConnection");
			
			psCategory=connection.prepareStatement("select * from category");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public void destroy()
	{
		try {
			
			if(psCategory!=null)
				psCategory.close();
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
    public Category() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ResultSet result=null;
		
		try {
			
			result=psCategory.executeQuery();
			
			PrintWriter out=response.getWriter();
			
			out.println("<html>");
			out.println("<body>");
			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Desc</td>");
			out.println("<td>Image</td>");
			out.println("</tr>");
			
			while (result.next())
			{
			    out.println("<tr>");
			    out.println("<td><a href='Products?categoryId=" +
			        result.getInt("categoryId") + "'>" +
			        result.getString(2) + "</a></td>");
			    out.println("<td>" + result.getString(3) + "</td>");
			    out.println("<td><img src='Images/" + result.getString(4) +
			        "' height='60px' width='60px'/></td>");
			    out.println("</tr>");
			}
			out.println("</table>");
			out.println("</body>");
			out.println("</html>");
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
