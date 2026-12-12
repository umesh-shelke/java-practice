package com.tka.dec_11;

public class PatternTask11 {
	public static void main(String[] args) {

		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= 3; j++) {

				if (i % 2 == 0) {
					System.out.print((char) (i + 64) + " ");
				} else
					System.out.print(i + " ");

			}
			System.out.println();
		}
	}
}
