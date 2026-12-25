package com.tka.dec_23_copy;

public class StudentMain {

	public static void main(String[] args) {
	
		Student s1=new Student();
		s1.accept(12, "Umesh", 90, 90, 90);
		int total=s1.totalmarks(90, 90, 90);
		s1.percentage(total);
		s1.grade();
		System.out.println(s1);

	}

}
