package com.tka.dec_10.Assignment;

public class StongNumber {

	public static void main(String[] args) {
		
		int num=145;
		int temp=num;
		
		int sum=0;
		
		while(num!=0) {
			int fact=1;
			int last=num%10;
			for(int i=1;i<=last;i++)
				fact=fact*i;
			
			sum=sum+fact;
			num=num/10;
			
		}
		num=temp;
		
      if(sum==num)
    	  System.out.println(num+" is Strong Number");
      else
    	  System.out.println(num +" is Not Strong");
	}

}
