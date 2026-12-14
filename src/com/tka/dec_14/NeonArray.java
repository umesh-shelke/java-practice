package com.tka.dec_14;

public class NeonArray {

	public static void main(String[] args) {
		
		int a[]= {0,1,2,3,4,5,6,7,8,9,10,11,22,48,99};
		
		for(int i=0;i<a.length;i++) {
			int num=a[i];
			int sq=num*num;
			int sum=0;
			while(sq!=0) {
				int last=sq%10;
				sum=sum+last;
				sq=sq/10;
				
			}
			
			if(sum==a[i])
				System.out.println(a[i]+" ");
				
		}
		
		

	}

}
