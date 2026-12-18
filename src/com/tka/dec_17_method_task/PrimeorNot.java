package com.tka.dec_17_method_task;

public class PrimeorNot {

	boolean prime(int num) {
		
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0)
				count++;
		}
		if(count==2)
			return true;
		else
			return false;
		
	}
}
