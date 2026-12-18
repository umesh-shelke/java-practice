package com.tka.dec_17_method_task;

public class MainProductDiscount {

	public static void main(String[] args) {
		
		int num1=5;
		int num2=10;
		
		ProductDiscount obj = new ProductDiscount();
		int total=obj.productprice(num1, num2);
		
		obj.discount(total);

	}

}
