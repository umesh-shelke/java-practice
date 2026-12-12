package com.tka.dec_11;

public class PatternTask9 {
	public static void main(String[] args) {

		int num = 1;
		for (int i = 1; i <=4 ; i++) {
			num=i;
			for (int j = 1; j <= 5; j++) {

				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}
	}
}
