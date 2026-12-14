package com.tka.dec_12;

import java.util.Scanner;

public class CubeRange {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number:");
		int first = sc.nextInt();
		System.out.println("Enter Second  Number:");
		int second = sc.nextInt();
     int cube=1;
		for (int i = first; i <= second; i++) {
			cube=i*i*i;
			System.out.println(cube);
		}
		
		sc.close();
	}
}
