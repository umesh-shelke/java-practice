package com.tka.dec_09.Assignmant;

import java.util.Scanner;

public class Question1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Number:");
		int num = sc.nextInt();
		int i = 1;
		long fact = 1;
		while (i <= num) {
			fact = fact * i;
			i++;
		}
		System.out.print("Factorial of " + num + " is " + fact + " ");

		sc.close();
	}
}
