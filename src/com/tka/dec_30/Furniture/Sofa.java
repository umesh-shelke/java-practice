package com.tka.dec_30.Furniture;

public class Sofa extends Furniture {

	int seats;
	
	public Sofa() {
		// TODO Auto-generated constructor stub
	}

	public Sofa(String type, double cost,String brand,int seats) {
		super(type,cost,brand);
		this.seats = seats;
	}

	@Override
	public String toString() {
		return "Sofa [type=" + type + ", cost=" + cost + ", brand=" + brand + ", seats=" + seats + "]";
	}

	
	
}
