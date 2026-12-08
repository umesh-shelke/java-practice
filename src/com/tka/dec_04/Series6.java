package com.tka.dec_04;

public class Series6 {

	public static void main(String[] args) {
		// power of 2
		// 2 4 8 16 32 64 128 256 512 1024

//		for (int i = 1; i <= 10; i++) {
//
//			System.out.print((1 << i) + " ");
//
//		}
		
		int power = 1;
		for (int i = 1; i <= 10; i++) {
		    power *= 2;
		    System.out.print(power + " ");
		}

	}

}
