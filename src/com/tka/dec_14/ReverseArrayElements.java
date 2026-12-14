package com.tka.dec_14;

public class ReverseArrayElements {

	public static void main(String[] args) {
		
         int a[]= {1,101,22,312,743,548};
		
		for(int i=0;i<a.length;i++) {
			
			int num=a[i];
			int rev=0;
			while(num!=0) {
				int last=num%10;
				rev=(rev*10)+last;
				num=num/10;
			}
			
			System.out.println(rev+" ");
				
		}

	}

}
