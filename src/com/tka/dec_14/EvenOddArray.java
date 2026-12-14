package com.tka.dec_14;

public class EvenOddArray {

	public static void main(String[] args) {
	
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		System.out.print("Even: ");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0)
			System.out.print(a[i]+" ");
		}
		System.out.println();
		
		System.out.print("Odd: ");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0)
			System.out.print(a[i]+" ");
		}

	}

}
