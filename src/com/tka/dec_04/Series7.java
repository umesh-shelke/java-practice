package com.tka.dec_04;

public class Series7 {

	public static void main(String[] args) {
		 //+0 +1 +1 +2 +3 +5 
		//1  1  2  3  5  8  13  21  34  55
		//Fibonacci series
		int a=1;
		int b=1;
		for(int i=1;i<=10;i++) {
			System.out.print(a+" ");
			int next=a+b;
			a=b;
			b=next;
			
				
		}

	}

}
