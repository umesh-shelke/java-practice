package com.tka.dec_12;

import java.util.Scanner;

public class EvenRange {

	public static void main(String[] args) {
		
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter First Number :");
   int first=sc.nextInt();
   System.out.println("Enter Second Number :");
   int second=sc.nextInt();
   
   for(int i=first;i<=second;i++) {
	   if(i%2==0)
		   System.out.println(i);
   }
   sc.close();
   
	}

}
