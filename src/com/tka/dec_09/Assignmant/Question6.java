package com.tka.dec_09.Assignmant;

import java.util.Scanner;
public class Question6 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter your Number:");
	int num=sc.nextInt();
	int temp=num;
	long sum=0;
	int count=0;
	
	//counter
	while (temp!= 0) {
        count++;
        temp =temp/10;
    }
	
	  temp=num;
	while(temp!=0) {
		int last=temp%10;
		long power=1;
		for(int i=1;i<=count;i++) {
			power=power*last;
		}
		sum=sum+power;
		temp=temp/10;
	}
	  if (sum == num)
          System.out.println(num + " is an Armstrong number");
      else
          System.out.println(num + " is not an Armstrong number");

	sc.close();
	
}
}
