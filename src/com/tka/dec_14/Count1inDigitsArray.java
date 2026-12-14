package com.tka.dec_14;

public class Count1inDigitsArray {

	public static void main(String[] args) {
		
       int[] a = { 2, 10, 40, 145, 123,111 };
   	int count=0;
		for (int i = 0; i < a.length; i++) {
		
			int num = a[i];
			
			while (num != 0) {
				int last = num % 10;
				if(last==1)
				count++;
				
				num = num / 10;
			}	
		
		
		}
		System.out.println("Total 1's Count:"+count);


	}

}
