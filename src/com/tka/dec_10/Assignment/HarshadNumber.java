package com.tka.dec_10.Assignment;

public class HarshadNumber {

	public static void main(String[] args) {
	int num=18;
	int temp=num,sum=0;
	while(num!=0) {
		int last=num%10;
		sum=sum+last;
		num=num/10;
		
	}
	   num=temp;
	      if(num%sum==0)
	    	  System.out.println(num+" is Harshad Number");
	      else
	    	  System.out.println(num+" is Not Harshad Number");

	
	}

}
