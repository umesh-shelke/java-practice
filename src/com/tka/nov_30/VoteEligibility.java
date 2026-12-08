package com.tka.nov_30;
import java.util.Scanner;
public class VoteEligibility {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age:");
		int age = sc.nextInt();
		if (age < 0) {
		    System.out.println("Invalid age");
		}
	  else if (age>=18) {
			System.out.println("Eligible for Vote");
		}
		else{
			System.out.println("Not Eligible for Vote");
			
			
			 sc.close();
		}
		
		
		
	}
}
