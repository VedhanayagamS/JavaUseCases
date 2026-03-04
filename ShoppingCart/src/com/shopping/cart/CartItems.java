package com.shopping.cart;
import java.util.*;
public class CartItems {
		Map<Product,Integer> cartProducts;
		int price;
		public CartItems() {
			cartProducts = new HashMap<>();
			price = 0;
		}
		
		public void addProduct(Product product) {
			cartProducts.put(product,cartProducts.getOrDefault(product, 0)+1);  
			price += product.price;
		}
		
		public void addQuantityProduct(Product product) {
			cartProducts.put(product,cartProducts.getOrDefault(product, 0)+1);  
		}
		public void deleteQuantityProduct(Product product) {
			cartProducts.put(product, cartProducts.get(product)-1);
		}
		public Map<Product,Integer>  showItems(){
			return cartProducts;
		}
		
		public int totalAmount() {
			return price;
		}
		
	}