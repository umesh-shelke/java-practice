package com.tka.dec_23;

public class Product {

	int pid;
	String pname;
	double price;
	int quantity;
	
	
	void accept(int pid,String pname,double price,int quantity) {
		this.pid=pid;
		this.pname=pname;
		this.price=price;
		this.quantity=quantity;	
	}
	
	void updateQty(int reqqty) {
		if(reqqty>0) {
		this.quantity=reqqty;
		System.out.println(this.quantity+" >>> Quantity updated successfully");
	}
		else
			System.err.println(reqqty+" >>> Invalid!, Quantity Should be > 0 ");
	}	
	
	void updatePrice(double reqPrice) {
		if(reqPrice>0) {
		this.price=reqPrice;
		System.out.println(this.price+">>>> Price updated successfully");
	}
		else
			System.err.println(reqPrice+" >>> Invalid!,Price should be > 0 ");
	}
	
	void display() {
		System.out.println("\n----Product Details---");
		System.out.println("Product ID:"+this.pid);
		System.out.println("Product Name:"+this.pname);
		System.out.println("Product Price:"+this.price);
		System.out.println("Product Quantity:"+this.quantity);
	}
	
}
