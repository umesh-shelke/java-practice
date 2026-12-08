package com.tka.dec_07;

public class PrimeNumber {
	public static void main(String[] args) {
		int num = 100;
		int count = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i == 0)
				count++;
		}
		if (count == 2)
			System.out.println("Prime number");
		else
			System.out.println("Not Prime");
	}
}
