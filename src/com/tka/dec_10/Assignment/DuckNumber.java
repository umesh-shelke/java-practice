package com.tka.dec_10.Assignment;

public class DuckNumber {

	public static void main(String[] args) {
		int num=1012;
		int temp=num;
		boolean iszero=false;
		while(num!=0) {
			int last=num%10;
			if(last==0)
				iszero=true;
			num=num/10;
			
		}
		num=temp;
		if(iszero)
			System.out.println(num+" is Duck Number");
		else
			System.out.println(num+" is Not Duck Number");

	}

}
