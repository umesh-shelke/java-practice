package com.tka.dec_17_method_task;

public class MainPrime {

	public static void main(String[] args) {
		
		int num=5;
		PrimeorNot obj=new PrimeorNot();
		
		if(obj.prime(num))
			System.out.println("Prime Number");
		else
			System.out.println("Not Prime");

	}

}
