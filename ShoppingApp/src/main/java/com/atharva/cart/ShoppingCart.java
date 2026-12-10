package com.atharva.cart;

import java.util.ArrayList;
import java.util.Iterator;

import com.atharva.beans.Product;

public class ShoppingCart implements Cart {
	ArrayList<Product> cartItems=new ArrayList<>();
	@Override
	public void addCart(Product objProduct) {
		// TODO Auto-generated method stub
		cartItems.add(objProduct);
	}

	@Override
	public void deleteProductFromCart(Product objProduct) {
		// TODO Auto-generated method stub
		cartItems.remove(objProduct);
	}

	@Override
	public Iterator<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return cartItems.iterator();
	}
}
