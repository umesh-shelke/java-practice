package com.tka.dec_14;

public class SumofDigitsArray {

	public static void main(String[] args) {
		
		int a[]= {1,10,22,333,1000};
		
		for(int i=0;i<a.length;i++) {
			int sum=0;
			int num=a[i];
			while(num!=0) {
			int last=num%10;
			sum=sum+last;
			num=num/10;
		
		}
		System.out.println(sum+" ");
		}
	}

}
