package com.tka.dec_30.Furniture;

public class Table  extends Furniture{

	String shape;
	
	public Table() {
		// TODO Auto-generated constructor stub
	}

	public Table(String type, double cost,String brand,String shape) {
		super(type,cost,brand);
		this.shape= shape;
	}

	@Override
	public String toString() {
		return "Table [type=" + type + ", cost=" + cost + ", brand=" + brand + ", shape=" + shape + "]";
	}

	
	
	
}
