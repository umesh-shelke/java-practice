package com.tka.dec_17_method_task;

public class PerfectNumber {

	boolean perfect(int num) {
		int sum = 0;
		for (int i = 1; i < num; i++) {
			if (num % i == 0)
				sum = sum + i;
		}
		if (sum == num)
			return true;
		else
			return false;
	}

}
