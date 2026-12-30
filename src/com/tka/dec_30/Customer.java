package com.tka.dec_30;

public class Customer {

	String name;
	long  phone_number;
	
	public Customer() {
		// TODO Auto-generated constructor stub
	}

	public Customer(String name, long phone_number) {
		this.name = name;
		this.phone_number = phone_number;
		
		
	}

	@Override
	public String toString() {
		return "Customer [name=" + name + ", phone_number=" + phone_number ;
	}

	
	
	
	
	
	
	
	

}
