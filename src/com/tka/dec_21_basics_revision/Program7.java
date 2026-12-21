package com.tka.dec_21_basics_revision;

public class Program7 {
	
public static void main(String[] args) {
	int a = 10;
	int b = --a + a-- - ++a + a++;
	       //9  +9   - 9 + 9

	System.out.println("a: " + a);//10
	System.out.println("b: " + b);//18
}
}
