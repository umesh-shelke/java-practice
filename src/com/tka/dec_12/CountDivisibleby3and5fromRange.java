package com.tka.dec_12;

import java.util.Scanner;

public class CountDivisibleby3and5fromRange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int first = sc.nextInt();
		System.out.println("Enter Second Number:");
		int second = sc.nextInt();
		int count = 0;
		for (int i = first; i <= second; i++) {
			if (i % 3 == 0 && i % 5 == 0)
				count++;
		}
		System.out.println("Count:" + count);

		sc.close();
	}

}
