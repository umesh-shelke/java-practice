package com.tka.dec_12;

import java.util.Scanner;

public class PrimeorNot{
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int num = sc.nextInt();
		boolean isprime=true;
		
		for (int i = 2; i < num; i++) {
			if(num%i==0)
				isprime=false;
			    break;
		}
		if(isprime)
			System.out.println(num+" is Prime Number ");
		else
			System.out.println(num+" is Not Prime Number ");
		
		sc.close();
	}
}
