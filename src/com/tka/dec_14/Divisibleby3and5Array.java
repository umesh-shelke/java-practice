package com.tka.dec_14;

public class Divisibleby3and5Array {

	public static void main(String[] args) {

		int a[] = { 15, 20, 45, 50, 60, 75, 22 };

		for (int i = 0; i < a.length; i++) {

			if (a[i] % 3 == 0 && a[i] % 5 == 0)
				
				System.out.print(a[i] + " ");
		}

	}

}
