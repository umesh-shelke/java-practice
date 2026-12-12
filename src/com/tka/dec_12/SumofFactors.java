package com.tka.dec_12;

import java.util.Scanner;

public class SumofFactors {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int num = sc.nextInt();
		int sum = 0;
		System.out.print("Sum of factors of " + num + " is ");
		for (int i = 1; i <= num; i++) {
			if (num % i == 0)
				sum = sum + i;

		}
		System.out.print(sum + " ");
		sc.close();

	}

}
