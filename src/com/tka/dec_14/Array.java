package com.tka.dec_14;

public class Array {

	public static void main(String[] args) {
		int a[]= {11,22,35,50};
		
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max)
				max=a[i];
		}
		
		System.out.println("Max : "+max);

	}

}
