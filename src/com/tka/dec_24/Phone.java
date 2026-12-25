package com.tka.dec_24;

public class Phone {

	int id;
	String brand;
	String model;
	int quantity;
	double price;
	
	Phone(){}
	
	Phone(int id,String brand,String model,int quantity,double price){
		this.id=id;
		this.brand=brand;
		this.model=model;
		this.quantity=quantity;
		this.price=price;
		
	}

	@Override
	public String toString() {
		return "Phone [id=" + id + ", brand=" + brand + ", model=" + model + ", quantity=" + quantity + ", price="
				+ price + "]";
	}

	

	

	
	
}
