package com.tka.dec_21_basics_revision;

public class Program3 {

	public static void main(String[] args) {
		
		int a = 5;
		int b = ++a + ++a + a++;
		       //6  + 7   + 7  

		System.out.println("a: " + a);//8
		System.out.println("b: " + b);//20 

	}

}
