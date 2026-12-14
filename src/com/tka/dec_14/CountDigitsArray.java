package com.tka.dec_14;

public class CountDigitsArray {

	public static void main(String[] args) {
		
		int a[]= {1,10,22,333,1000};
		
		for(int i=0;i<a.length;i++) {
			
			int num=a[i];
			int count=0;
			while(num!=0) {
				count++;
				num=num/10;
			}
			
			System.out.println(count+" ");
				
		}

	}

}
