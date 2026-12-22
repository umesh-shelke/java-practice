package com.tka.dec_22;

public class StudentInfoMain {

	public static void main(String[] args) {
		
		StudentInfo s1=new StudentInfo();
		int marks[]= {90,80,70,60,40};
		s1.accept(1, "Umesh Shelke", marks);
		s1.display();

	}

}
