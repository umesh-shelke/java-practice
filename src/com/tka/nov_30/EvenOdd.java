package com.tka.nov_30;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int num = sc.nextInt();
		if (num % 2 == 0) {
			System.out.println(num + " is Even Number.");
		} else {
			System.out.println(num + " is Odd Number.");
		}
		sc.close();
	}

}
