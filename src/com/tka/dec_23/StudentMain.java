package com.tka.dec_23;

public class StudentMain {

	public static void main(String[] args) {
		
		Student s1= new Student();
		s1.createStudent(1, "Umesh", "B.Tech", 82.40f);
		System.out.println(s1);
		s1.updateCourse("M.Tech");
		s1.updateName("Umesh Shelke");
		s1.updatePer(101.02f);
		System.out.println(s1);
	}

}
