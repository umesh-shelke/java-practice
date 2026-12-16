package com.tka.dec_14;

public class SumofFirstandLastDigits {

	public static void main(String[] args) {

		int[] a = { 2, 10, 40, 145, 123, 111 };

		for (int i = 0; i < a.length; i++) {
			int sum = 0;
			int num = a[i];

			int last = num % 10;

			while (num >= 10) {
				num /= 10;
			}

			int first = num;
			sum = sum + last + first;

			System.out.println(sum + " ");

		}

	}

}
