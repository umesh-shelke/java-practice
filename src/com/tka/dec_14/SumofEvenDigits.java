package com.tka.dec_14;

public class SumofEvenDigits {

	public static void main(String[] args) {
		
		int[] a = { 1, 2, 10, 40, 145, 123 };
		for (int i = 0; i < a.length; i++) {

			int num = a[i];
			int sum = 0;
			
			while (num != 0) {
				int last = num % 10;
				if(last%2==0)
				sum=sum+last;
				
				num = num / 10;
			}
			
			
		
		System.out.println(sum+ " ");


	}
		

	}

}
