package com.tka.dec_10;


public class Palindrome1to10000{
public static void main(String[] args) {
	for(int num=1;num<=10000;num++) {
	long rev=0;
	int temp=num;
	while(num!=0) {
		int last=num%10;
		rev=(rev*10)+last;
		num=num/10;
	}
	num=temp;
	if(rev==num)
	System.out.println(num);
	}
	
	
}
}

