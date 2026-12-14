package com.tka.dec_14;

public class ProductofDigitsArray {

	public static void main(String[] args) {

		int[] a = { 1, 2, 10, 40, 145, 123 };

		for (int i = 0; i < a.length; i++) {

			int num = a[i];
			int product = 1;

			while (num != 0) {
				int last = num % 10;

				product = product * last;
				num = num / 10;
			}

			System.out.println(product + " ");

		}

	}

}
