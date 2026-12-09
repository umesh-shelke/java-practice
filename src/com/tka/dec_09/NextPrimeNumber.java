package com.tka.dec_09;

public class NextPrimeNumber {
public static void main(String[] args) {
	int num=15;
	int primecount=0;

	for(int n=num+1;true;n++) {
		int cnt=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0)
				cnt++;
		
	}
		if(cnt==2) {
			System.out.println("Previous Prime: "+n);
			primecount++;
		
		if(primecount==5)
			break;
		}
	}
	}
}


