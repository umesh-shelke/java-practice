package com.tka.dec_30.Furniture;

public class Furniture {
	String type;
	double cost;
	String brand;
	
	public Furniture() {
		// TODO Auto-generated constructor stub
	}

	public Furniture(String type, double cost,String brand) {
		super();
		this.type = type;
		this.cost = cost;
		this.brand=brand;
	}

	@Override
	public String toString() {
		return "Furniture [type=" + type + ", cost=" + cost + ", brand=" + brand + "]";
	}

	
	
	
	
}
