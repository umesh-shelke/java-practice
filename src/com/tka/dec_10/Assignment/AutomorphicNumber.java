package com.tka.dec_10.Assignment;

public class AutomorphicNumber {

	public static void main(String[] args) {
		int num=25;
		int sq=num*num;
	
		int div=1;
		int temp=num;
		while(num!=0) {
			div=div*10;
			num=num/10;
			
		}
		      num=temp;
			if(sq%div==num)
				System.out.println(num+" is AutomorphicNumber");
			else
				System.out.println(num+" is AutomorphicNumber");
			
		

	}

}
