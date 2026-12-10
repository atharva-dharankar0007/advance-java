package com.atharva.cart;

import java.util.Iterator;

import com.atharva.beans.Product;

public interface Cart {
	public void addCart(Product objProduct);
	public void deleteProductFromCart(Product objProduct);
	public Iterator<Product> getAllProducts();
}
