package com.tka.dec_18;

public class Product {

	int pid;
	String pname;
	String category;
	double price;

	void createProduct(int pid, String pname, String category, double price) {
		this.pid = pid;
		this.pname = pname;
		this.category = category;
		this.price = price;
		System.out.println("\n" + this.pname + " >>>>> Product added Successful......");

	}

	void displayProduct() {
		System.out.println("\n Print Product Detaiils......");
		System.out.println("Product Id :" + this.pid);
		System.out.println("Product Name :" + this.pname);
		System.out.println("Product Category :" + this.category);
		System.out.println("Product Price :" + this.price);

	}
}
