package com.tka.dec_14;

public class PalindromeArray {

	public static void main(String[] args) {
		
		int a[]= {1,2,3,4,5,6,7,8,9,10,11,22,48,99};
		
		for(int i=0;i<a.length;i++) {
			
			long sum=0;
			int num=a[i];
			while(num!=0) {
				int last=num%10;
				sum=(sum*10)+last;
				num=num/10;
			}
			
			if(sum==a[i])
			System.out.println(a[i]+" ");
		}	
			
		
		
		
	
	}

}
