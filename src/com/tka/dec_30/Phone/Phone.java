package com.tka.dec_30.Phone;

public class Phone {

	
	int modelNo;
	String model_name;
	double cost;
	
	public Phone() {
		// TODO Auto-generated constructor stub
	}

	public Phone(int modelNo, String model_name, double cost) {
		super();
		this.modelNo = modelNo;
		this.model_name = model_name;
		this.cost = cost;
	}

	@Override
	public String toString() {
		return "Phone [modelNo=" + modelNo + ", model_name=" + model_name + ", cost=" + cost + "]";
	}
	
}
