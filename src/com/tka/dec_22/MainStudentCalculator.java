package com.tka.dec_22;

public class MainStudentCalculator {

	public static void main(String[] args) {
		
		StudentCalculator s1=new StudentCalculator();
		s1.accept(1, "Umesh", 90, 90, 90);
		s1.totalmarks();
		s1.percentage();
		s1.display();

	}

}
