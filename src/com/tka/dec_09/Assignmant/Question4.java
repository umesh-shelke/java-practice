package com.tka.dec_09.Assignmant;

import java.util.Scanner;
public class Question4 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter your Number:");
	int num=sc.nextInt();
	long rev=0;
	int temp=num;
	while(num!=0) {
		int last=num%10;
		num=num/10;
		rev=(rev*10)+last;
	}
	System.out.print("Reverse of "+temp+" is " +rev);
	
	sc.close();
	
}
}

