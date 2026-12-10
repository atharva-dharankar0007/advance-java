package com.atharva;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.atharva.beans.Product;
import com.atharva.cart.Cart;
import com.atharva.cart.ShoppingCart;

/**
 * Servlet implementation class AddCart
 */
@WebServlet("/AddCart")
public class AddCart extends HttpServlet {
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
		String temp=request.getParameter("categoryId");
		if(temp==null)
		{
			response.sendRedirect("Category");
			return;
		}
		int categoryId=Integer.parseInt("temp");
		
		temp=request.getParameter("productId");
		int productId=Integer.parseInt("temp");
		
		temp=request.getParameter("price");
		float price=Float.parseFloat("temp");
		
		Product objProduct=new Product(categoryId,productId,price);
		
		Cart objCart=(Cart)session.getAttribute("cart");
		
		if(objCart==null)
		{
			objCart=new ShoppingCart();
			session.setAttribute("cart", objCart);
		}
		
		objCart.addCart(objProduct);
		response.sendRedirect("ListCart");
	}

}
