package com.tka.dec_17_method_task;

public class ProductDiscount {

	int productprice(int price1,int price2) {
		int total=price1+price2;
		return total;
		
	}
	
	void discount(int total) {
		double discount=(total*10)/100.0;
		double ans=total-discount;
		System.out.println("Total Payable:"+ans);
		
	}
			
}
