package com.tka.dec_03;
import java.util.Scanner;
public class Average {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	
	System.out.println("Enter First Value: ");
	int a= sc.nextInt();
	System.out.println("Enter Second Value:");
	int b= sc.nextInt();
	System.out.println("Enter Third Value:");
	int c= sc.nextInt();
	double avg=0;
	avg=(a+b+c)/3.0;
	
	System.out.println("Average :"+avg);
	sc.close();
}
}
