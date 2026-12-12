package com.tka.dec_10.Assignment;

public class Palindrome {

	public static void main(String[] args) {
		int num=12221;
		int temp=num;
		int sum=0;
		while(num!=0) {
			int last=num%10;
			sum=(sum*10)+last;
			num=num/10;
			
		}
		num=temp;
		if(sum==num)
			System.out.println(num+" is Palindrome");
		else
			System.out.println(num+" Not Palindrome");

	}

}
