package com.tka.dec_19_sat;

public class Pattern15 {

	public static void main(String[] args) {

		int y = 5236;
		int num = y;
		int rev = 0;
		while (num != 0) {
			int last = num % 10;
			rev = (rev * 10) + last;
			num = num / 10;

		}

		while (rev != 0) {

			int last = rev % 10;
			for (int j = 1; j <= last; j++) {
				System.out.print(last + " ");
			}
			System.out.println();
			rev = rev / 10;

		}

	}

}
