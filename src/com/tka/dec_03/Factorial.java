package com.tka.dec_03;
import java.util.Scanner;
public class Factorial {
public static void main(String[] args) {
	int fact=1;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Number:");
	int n=sc.nextInt();
	//int n=5;
	for(int i=1;i<=n;i++) {
		fact=fact*i;
	}
	System.out.print("Factorial of "+n+" is "+fact);
	sc.close();
}
}
