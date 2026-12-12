package com.tka.dec_09.Assignmant;

import java.util.Scanner;
public class Question2 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter your Number:");
	int num=sc.nextInt();
	int sum=0;
	while(num!=0) {
		int last=num%10;
		sum=sum+last;
		num=num/10;
	}
	System.out.print("Sum of Digits:" +sum);
	
	sc.close();
	
}
}
