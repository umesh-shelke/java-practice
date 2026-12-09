package com.tka.dec_09;

public class PrimeNumber {
public static void main(String[] args) {
	int num=15;
	int primecount=0;

		int cnt=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0)
				cnt++;
		
	}
		if(cnt==2) {
			System.out.println("Previous Prime: "+num);
			primecount++;
		
		
	}
	}
}



