package com.tka.dec_17;

public class AdditionandAvg {

	int sum(int a, int b) {
		int c = a + b;
		return c;
	}

	double avg(int tot) {
		double avg = tot / 2.0;
		return avg;

	}

	void avgSquare(double avg) {
		double avgsq = avg * avg;
		System.out.println("AVG Square:" + avgsq);
	}
}
