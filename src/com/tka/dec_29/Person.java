package com.tka.dec_29;

public class Person {
	
  int adharId;
  String name;
  int age;
  
  
  public Person() {
	
}


  public Person(int adharId, String name, int age) {
	
	this.adharId = adharId;
	this.name = name;
	this.age = age;
  }
  
  
  void msg() {
	  System.out.println("Parent Class --->>> Person Class !!");
  }


	
}
