package com.tka.dec_30.Vehicle;

public class Vehicle {

	String make;
	String model;
	int year;
	
	public Vehicle() {
		// TODO Auto-generated constructor stub
	}

	public Vehicle(String make, String model, int year) {
		super();
		this.make = make;
		this.model = model;
		this.year = year;
	}

	@Override
	public String toString() {
		return "Vehicle [make=" + make + ", model=" + model + ", year=" + year + "]";
	}
	
	
	
	
	
}
