package com.tka.dec_30.Vehicle;

public class Car  extends Vehicle{

	int number_of_doors;
	String type;
	
	public Car() {
		// TODO Auto-generated constructor stub
	}

	public Car(String make, String model, int year,int number_of_doors, String type) {
		super(make,model,year);
		this.number_of_doors = number_of_doors;
		this.type = type;
	}

	@Override
	public String toString() {
		return "Car [make=" + make + ", model=" + model + ", year=" + year + ", number_of_doors=" + number_of_doors
				+ ", type=" + type + "]";
	}
	
	
	
	
}
