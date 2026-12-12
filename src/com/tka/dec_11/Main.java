package com.tka.dec_11;

public class Main {

	public static void main(String[] args) {
		int range = 5;
		for (int i = 1; i <= range; i++) {
			for (int j = 1; j <= range; j++) {
			
				if(i==3 && j==3)
				System.out.print("@ ");
				else
				System.out.print("* ");

			}
			System.out.println();
		}

	}

}
