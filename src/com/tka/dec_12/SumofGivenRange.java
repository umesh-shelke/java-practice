package com.tka.dec_12;

import java.util.Scanner;

public class SumofGivenRange {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int first = sc.nextInt();
		System.out.println("Enter Second  Number:");
		int second = sc.nextInt();

		int sum = 0;
		for (int i = first; i <= second; i++) {
			sum = sum + i;
		}
		System.out.println("Total Sum :" + sum);
		sc.close();
	}
}
