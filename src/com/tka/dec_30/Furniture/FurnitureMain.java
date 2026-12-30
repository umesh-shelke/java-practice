package com.tka.dec_30.Furniture;

public class FurnitureMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Furniture f1=new Furniture("Seatware",1200,"Nilkamal");
		System.out.println(f1);
		System.out.println("=================");
		
		Chair c1= new Chair("Seatware",1000,"Nilkamal",4);
		System.out.println(c1);
		System.out.println("=================");
		
		Table t1=new Table("Tables",5000,"Sonata","Rectangle");
		System.out.println(t1);
		System.out.println("=================");
		
		Sofa s1=new Sofa("Sleeware",500,"Sleepwell",5);
		System.out.println(s1);	
		
	}

}
