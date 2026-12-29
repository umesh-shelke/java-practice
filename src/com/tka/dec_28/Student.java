package com.tka.dec_28;

public class Student {

	private int id;
	private String name;
	private double percentage;
	
	public Student(){}
	
	public Student(int id,String name,double percentage){
		this.id=id;
		this.name=name;
		this.percentage=percentage;
		
	}
	
	//ID
	public void setID(int id) {
		if(id>0) {
			this.id=id;
			System.out.println(id+" ID updated Successfully");
		}
		else
			System.err.println(id +" Invalid ID");
	}
	
	public int getID() {
		return id;
	}
	
	//Name
	public void setName(String name) {
		if(name!=null) {
			this.name=name;
			System.out.println(name+" Name updated Successfully");
		}
		else
			System.err.println(name+" Invalid Name");
	}
	
	public String getName() {
		return name;
	}
	
	//Percentage
	public void setPercentage(double percentage) {
		if(percentage>=0 && percentage<=100 ) {
			this.percentage=percentage;
			System.out.println(percentage+" Percentageupdated Successfully");
		}
		else
			System.err.println(percentage +" Invalid Percentage");
	}
	
	public double getPercentage() {
		return percentage;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", percentage=" + percentage + "]";
	}
	
	
	
	
}
