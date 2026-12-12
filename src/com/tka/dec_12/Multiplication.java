package com.tka.dec_12;

import java.util.Scanner;

public class Multiplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int first = sc.nextInt();
		System.out.println("Enter Second Number:");
		int second = sc.nextInt();
		int product = 1;
		for (int i = first; i <= second; i++) {
			product = product * i;
		}
		System.out.println("Total Product:" + product);

		sc.close();

	}
}
