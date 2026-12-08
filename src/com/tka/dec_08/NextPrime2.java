package com.tka.dec_08;

public class NextPrime2 {
	public static void main(String[] args) {
		int n = 15;
		int num = n + 1;
		while (true) {

			boolean isprime = n > 1;
			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					isprime = false;
					break;
				}
			}

			if (isprime)
				break;
			num++;
		}
		System.out.println("Next prime to " + n + " is " + num);

	}
}
