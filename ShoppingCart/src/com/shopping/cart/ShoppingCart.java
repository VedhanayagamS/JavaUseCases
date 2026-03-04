package com.shopping.cart;
import java.util.*;
public class ShoppingCart {
	public static void main(String[] args) {
		CartItems cartObj = new CartItems();
		
		Product productObj1 = new Product(1,"Nike Air Force 1'07",10000);
		Product ProductObj2 = new Product(2,"H&M regular fit shirt",1799);
		Product ProductObj3 = new Product(3,"Iphone 17 pro max 1TB",189000);
		
		cartObj.addProduct(productObj1);
		cartObj.addProduct(ProductObj2);
		cartObj.addProduct(ProductObj3);
		cartObj.addProduct(ProductObj3);
		
		System.out.println("Items in cart : " + cartObj.showItems());
		System.out.println("==> Total amount in cart is : " + cartObj.totalAmount() + " <== ");
		Map<Product,Integer> map = cartObj.showItems();
		for(Product product : map.keySet()) {
			System.out.println(product.productName+map.get(product));
		}
	}
}
