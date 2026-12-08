package com.tka.dec_03;
import java.util.Scanner;
public class Calculator {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter First Number:");
	int x=sc.nextInt();
	System.out.println("Enter Second Number:");
	int y=sc.nextInt();
	System.out.println("------Arithmetic Operation-------");
	System.out.println("1. Addiotion 2. Substraction 3.Multiplication 4. Division 5.Exit ");
	int op=sc.nextInt();
	
	switch(op){
	case 1:
		System.out.println("Addition of X and Y is "+(x+y));
		break;
	case 2:
		System.out.println("Subtraction of X and Y is "+(x-y));
		break;
		
	case 3:	
		System.out.println("Multiplication of X and Y is "+(x*y));
		break;
	case 4:
		System.out.println("Division of X and Y is "+(x/y));
		break;
		
	default:
		System.out.println("Exit! Thank you");
		
	}
	
	
	sc.close();
	
}
	
}
