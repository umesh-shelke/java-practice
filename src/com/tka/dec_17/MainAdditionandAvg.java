package com.tka.dec_17;

public class MainAdditionandAvg {

	public static void main(String[] args) {

		AdditionandAvg obj = new AdditionandAvg();

		int num1 = 2;
		int num2 = 9;

		int sumRes = obj.sum(num1, num2);

		System.out.println("Sum:" + sumRes);

		double avg = obj.avg(sumRes);

		System.out.println("AVG:" + avg);

		obj.avgSquare(avg);

	}

}
