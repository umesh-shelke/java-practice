package com.tka.dec_15;

public class ProductMain {

	public static void main(String[] args) {
		
		System.out.println("www.amazon.com/product/");
		
		Product p1 =new Product();
		p1.pid=1;
		p1.pname="Samsung";
		p1.cost=150000;
		p1.category="Electronics";
		
		System.out.println("------Product Details------");
		System.out.println("Product Id :"+p1.pid);
		System.out.println("Product Name :"+p1.pname);
		System.out.println("Product Cost :"+p1.cost);
		System.out.println("Product Category :"+p1.category);
		

	}

}
