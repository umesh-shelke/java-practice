package com.tka.dec_17_method_task;

public class MainPerfectNumber {

	public static void main(String[] args) {

		int num = 6;

		PerfectNumber obj = new PerfectNumber();

		if (obj.perfect(num))
			System.out.println(num + " Perfect Number");
		else
			System.out.println(num + " Not Perfect Number");

	}

}
