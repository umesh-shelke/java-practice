package com.tka.dec_30.Phone;

public class LandLine extends Phone {
	String brand;

	public LandLine() {
		// TODO Auto-generated constructor stub
	}

	public LandLine(int modelNo, String model_name, double cost,String brand) {
		super(modelNo,model_name,cost);
		this.brand=brand;
	}

	void ring() {
		System.out.println(model_name + " is ringing "); 
		}
	
	
	@Override
	public String toString() {
		return "LandLine [modelNo=" + modelNo + ", model_name=" + model_name + ", cost=" + cost + ", brand=" + brand
				+ "]";
	}
	
}

