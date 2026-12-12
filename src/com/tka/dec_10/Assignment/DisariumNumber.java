package com.tka.dec_10.Assignment;

public class DisariumNumber {

	public static void main(String[] args) {
		int num=89;
		int temp=num;
		int pos=0;
		int sum=0;
	
		while(num!=0) {
			pos++;
			num=num/10;
		}
			num=temp;
		while(num!=0) {
			int last=num%10;
			sum=sum+(int)Math.pow(last, pos);
			pos--;
			num=num/10;
			
		}
		
		num=temp;
		System.out.println("Sum:"+sum+" ");
		
		if(sum==num)
			System.out.println(num+" is Disarium Number");
		else
			System.out.println(num+" is Not Disarium Number");

	}

}
