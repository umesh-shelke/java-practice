package com.tka.dec_11;

public class PracticalTask6 {
	public static void main(String[] args) {

	   int num=5;
		for (int i = 1; i <= 5; i++) {
			
			for (int j = 5; j >= i; j--) {
				num=j;
				  System.out.print(num+" ");
				  num--;
				  
			}
			System.out.println();
		}
	}
}
