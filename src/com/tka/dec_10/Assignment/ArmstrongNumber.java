package com.tka.dec_10.Assignment;

public class ArmstrongNumber {
public static void main(String[] args) {
	int num=153;
	int temp=num;
	int count=0;
	int sum=0;
	
	while(num!=0) {
		count++;
		num=num/10;
		
	}
	num=temp;
	
	while(num!=0) {
		int last=num%10;
		sum=sum+(int) Math.pow(last, count);
		num=num/10;
	}
	num=temp;
	if(sum==num)
		System.out.println(num+" is Armstrong");
	else
		System.out.println(num+" Not Armstrong");
	
}

}
