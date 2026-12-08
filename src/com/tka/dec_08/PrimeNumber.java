package com.tka.dec_08;

public class PrimeNumber {
	public static void main(String[] args) {
		int n = 1;
		int count = 2;
		for (int i = 2; i < Math.sqrt(n); i++) {
			if (n % i == 0)
				count++;
			break;
		}
		if (count == 2 && n != 0 && n != 1)
			System.out.print(n + ":Prime Number" + " ");
		else
			System.out.println(n + ":Not Prime Number");

	}

}
