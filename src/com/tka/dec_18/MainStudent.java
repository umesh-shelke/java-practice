package com.tka.dec_18;

public class MainStudent {

	public static void main(String[] args) {

		Student s1 = new Student();
		s1.createStudent(1, "Umesh Shelke", "CSE", 161);
		s1.displayStudent();

		Student s2 = new Student();
		s2.createStudent(2, "Aditya Karn", "CSE", 150);
		s2.displayStudent();

	}

}
