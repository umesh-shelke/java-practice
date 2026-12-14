package com.tka.dec_14;

public class EvenOddCountArray {

	public static void main(String[] args) {
		
		int[] a = { 1, 2, 10, 40, 145, 123 };

		int evencount=0;
			int oddcount=0;
		for (int i = 0; i < a.length; i++) {
			int num=a[i];
			while (num != 0) {
				int last = num % 10;
				if(last%2==0)
					evencount++;
				else
					oddcount++;
				
				num = num / 10;
			}
			
			
		}
		System.out.println("Even Count:"+evencount);
		System.out.println("Odd Count:"+oddcount);
		

	}

}
