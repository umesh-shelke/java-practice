package com.tka.dec_30.Phone;

public class Smartphone  extends Phone{

	int ram;
	int storage;
	
	
	public Smartphone() {
		// TODO Auto-generated constructor stub
	}


	public Smartphone(int modelNo, String model_name, double cost,int ram, int storage) {
		super(modelNo,model_name,cost);
		this.ram = ram;
		this.storage = storage;
	}

	void browse() {
		System.out.println(model_name + " is browsing the internet"); 
		}
	
	
	@Override
	public String toString() {
		return "Smartphone [modelNo=" + modelNo + ", model_name=" + model_name + ", cost=" + cost + ", ram=" + ram
				+ ", storage=" + storage +"]";
	}
	
}
