package com.tka.dec_10.Assignment;

public class Spynumber {
public static void main(String[] args) {
	
	int num=124;
	int sum=0,product=1;
	int temp=num;
	while(num!=0) {
		int last=num%10;
		sum=sum+last;
		product=product*last;
		num=num/10;
		
	}	
	System.out.println("sum:"+sum+" "+"product :"+product);
      num=temp;
	if(sum==product)
		System.out.println(num+" is Spy Number");
	else
		System.out.println(num+" is Not Spy Number");
}
}
