package com.tka.dec_14;

public class SmallestDigitArray {

	public static void main(String[] args) {
		
		int[] a = { 2, 10, 40, 145, 123 };
		
		for (int i = 0; i < a.length; i++) {
			int min=9;
			int num = a[i];
			
			while (num != 0) {
				int last = num % 10;
				if(last<min)
					min=last;
				
				num = num / 10;
			}	
		
		System.out.println(min+ " ");

		}
	

	}

}
