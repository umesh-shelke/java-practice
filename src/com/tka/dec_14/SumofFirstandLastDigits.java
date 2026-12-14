package com.tka.dec_14;

public class SumofFirstandLastDigits {

	public static void main(String[] args) {
		
		int[] a = { 2, 10, 40, 145, 123,111 };
				
		for (int i = 0; i < a.length; i++) {
					int sum=0;
					int num = a[i];
					
					while (num != 0) {
						int last = num % 10;
						sum=sum+last;
						
						num = num / 10;
					}	
				if(sum%2==0)
				System.out.println(a[i]+ " ");

				}

	}

}
