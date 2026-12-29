package com.tka.dec_29;

public class CollegeAppMain {

	public static void main(String[] args) {
		
		System.out.println("Welocome to IIT Bombay ");
		System.out.println("========================== ");
		System.out.println("Student >>>");
		Student s1 =new Student(1234,"Umesh Shelke",22,"B.Tech",82.4f);
		System.out.println(s1);
		System.out.println("========================== ");
		System.out.println("Staff >>>");
		Staff st1 = new Staff(4567,"Aditya ",20,"BSc",301455.00);
		System.out.println(st1);
		System.out.println("========================== ");
		System.out.println("Teacher >>>");
		Teacher t1= new Teacher(6789,"Kiran Sir",40,"Java Full Stack",4000);
		System.out.println(t1);
		
		System.out.println("========================== ");
		s1.msg();
		
		
		
		
		

	}

}
