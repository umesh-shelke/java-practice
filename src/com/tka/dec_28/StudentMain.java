package com.tka.dec_28;

public class StudentMain {

	public static void main(String[] args) {
	
		Student s1=new Student(121,"Umesh Shelke",82.40);
		System.out.println(s1);
		s1.setID(0);
		s1.setName("Aditya");
		s1.setPercentage(-545);
		System.out.println(s1.getID());
		System.out.println(s1.getName());
		System.out.println(s1.getPercentage());
		System.out.println(s1);
		
		System.out.println("=========================");
		s1.setID(1000);
		s1.setName("Aditya chavan");
		s1.setPercentage(80.3);
		System.out.println(s1.getID());
		System.out.println(s1.getName());
		System.out.println(s1.getPercentage());
		System.out.println(s1);

	}

}
