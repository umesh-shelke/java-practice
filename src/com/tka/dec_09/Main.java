package com.tka.dec_09;

public class Main {
	public static void main(String[] args) {
		int n = 15;
		int num = n + 1;
		while (true) {
			boolean isprime = true;
			for (int i = 2; i < num / 2; i++) {
				if (num % i == 0)
					isprime = false;
				break;

			}
			if (isprime)
				break;
			num++;
		}

		System.out.println("Next prime of " + n + " is " + num);
	}
}
