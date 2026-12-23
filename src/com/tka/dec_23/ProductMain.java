package com.tka.dec_23;

public class ProductMain {

	public static void main(String[] args) {
		
		Product p1=new Product();
		p1.accept(1, "Samsung Mobile", 10000, 1);
		p1.display();
		p1.updatePrice(25000);
		p1.updateQty(2);
		p1.display();
		p1.updatePrice(-44551);
		p1.updateQty(-0111);
		p1.display();

	}

}
