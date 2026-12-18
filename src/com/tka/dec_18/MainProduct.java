package com.tka.dec_18;

public class MainProduct {

	public static void main(String[] args) {

		Product p1 = new Product();
		p1.createProduct(1, "Samsung", "Electronics", 35000.00);
		p1.displayProduct();

		Product p2 = new Product();
		p2.createProduct(2, "HP 15s Laptop", "Electronics", 45000.00);
		p2.displayProduct();

	}

}
