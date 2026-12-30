package com.tka.dec_30.Phone;

public class Mobile extends Phone {
	
	String brand;
	int storage;
	
	
	public Mobile() {
		// TODO Auto-generated constructor stub
	}
	
	public Mobile(int modelNo, String model_name, double cost,String brand, int storage) {
		super(modelNo,model_name,cost);
		this.brand = brand;
		this.storage = storage;
	}

	void call() {
		System.out.println(model_name + " is making a call"); 
		}
	
	
	
	@Override
	public String toString() {
		return "Mobile [modelNo=" + modelNo + ", model_name=" + model_name + ", cost=" + cost + ", brand=" + brand
				+ ", storage=" + storage + "]";
	}
	
}
