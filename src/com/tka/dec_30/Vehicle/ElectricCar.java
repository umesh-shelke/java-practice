package com.tka.dec_30.Vehicle;

public class ElectricCar extends Car {
	
	String battery_capacity;
	String range;
	
	public ElectricCar() {
		// TODO Auto-generated constructor stub
	}

	public ElectricCar(String make, String model, int year,int number_of_doors, String type,String battery_capacity, String range) {
		super(make,model,year,number_of_doors,type);
		this.battery_capacity = battery_capacity;
		this.range = range;
	}

	@Override
	public String toString() {
		return "ElectricCar [number_of_doors=" + number_of_doors + ", type=" + type + ", make=" + make + ", model="
				+ model + ", year=" + year + ", battery_capacity=" + battery_capacity + ", range=" + range + "]";
	}

	
	
	
	
	
	
	
}
