package com.tka.dec_30.Vehicle;

public class VehicleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vehicle v1=new Vehicle("Toyota","Fortuner",2014);
		System.out.println(v1);
		System.out.println("======================");
		
		Car c1=new Car("Mahindra","Bolero",2005,4,"Diesel");
		System.out.println(c1);
		System.out.println("======================");
		
		ElectricCar e1=new ElectricCar("TATA","Nexon",2014,4,"Electric","240mAH","70km");
		System.out.println(e1);
		
	}

}
