package com.tka.dec_14;

public class LargestDigitSumArray {

	public static void main(String[] args) {
		
		int[] a = { 1, 2, 10, 40, 145, 123 };
		int max=0;
		for (int i = 0; i < a.length; i++) {

			int num = a[i];
			int sum = 0;
			
			while (num != 0) {
				int last = num % 10;
				sum=sum+ last;
				num = num / 10;
			}
			if(sum>max)
				max=sum;
			
		}
		System.out.println(max+ " ");


	}

}
