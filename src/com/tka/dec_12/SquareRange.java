package com.tka.dec_12;

import java.util.Scanner;

public class SquareRange {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int first = sc.nextInt();
		System.out.println("Enter Second  Number:");
		int second = sc.nextInt();
     int sq=1;
		for (int i = first; i <= second; i++) {
			sq=i*i;
			System.out.println(sq);
		}
		
		sc.close();
	}
}
