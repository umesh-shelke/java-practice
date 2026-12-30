package com.tka.dec_30.Furniture;

public class Chair  extends Furniture{

	int legs;
	
	public Chair() {
		// TODO Auto-generated constructor stub
	}

	public Chair(String type, double cost,String brand,int legs) {
		super(type,cost,brand);
		this.legs=legs;
	}

	@Override
	public String toString() {
		return "Chair [type=" + type + ", cost=" + cost + ", brand=" + brand + ", legs=" + legs + "]";
	}

	
	
}
