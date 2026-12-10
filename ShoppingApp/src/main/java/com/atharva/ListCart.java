package com.atharva;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;

import com.atharva.beans.Product;
import com.atharva.cart.Cart;

/**
 * Servlet implementation class ListCart
 */
@WebServlet("/ListCart")
public class ListCart extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session=request.getSession(false);
		if(session==null)
		{
			response.sendRedirect("Login.html");
			return;
		}
		PrintWriter out=response.getWriter();
		
		out.println("<html>");
		out.println("<body>");
		out.println("Welcome <b>"+session.getAttribute("userName")+"</b><br>");
		out.println("<a href='Logout'>Logout</a>");
		Cart objCart=(Cart)session.getAttribute("cart");
		
		if(objCart==null)
		{
			out.println("No product added in cart");
		}
		else
		{
			out.println("<table border=1>");
			out.println("<tr>");
			out.println("<td>Category ID </td>");
			out.println("<td>Products</td>");
			out.println("<td>Price</td>");
			
			Iterator<Product> iter=objCart.getAllProducts();
			double total=0;
			
			while(iter.hasNext())
			{
				Product objProduct=iter.next();
				out.println("<tr>");
				out.println("<td>"+objProduct.getCategoryId()+"</td>");
				out.println("<td>"+objProduct.getProductId()+"</td>");
				out.println("<td>"+objProduct.getPrice()+"</td>");
				out.println("<tr>");
				total+=objProduct.getPrice();
			}
			out.println("</table>");
			out.println("<h3>Total: "+total+"<h3>");
			out.println("</body>");
			out.println("</html>");
		}
	}

}
