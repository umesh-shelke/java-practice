package com.tka.dec_04;

public class EvenOdd {

	public static void main(String[] args) {
		for (int i = 2; i <= 10; i++) {
			if (i % 2 == 0)
				System.out.print(i + " ");
		}

		for (int i = 1; i < 10; i++) {
			if (i % 2 != 0)
				System.out.print(i + " ");
		}

	}

}
