package com.tka.dec_16;

public class LogicalPrograms {

	void factorial(int num) {
		long fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
			
		}
		System.out.println("Factorial of "+num+" is "+fact);

	}

	void primeNumber(int num) {
		
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0)
				count++;
		}
		
		if(count==2)
			System.out.println(num+" is Prime Number");
		else
			System.out.println(num+" is Not Prime Number");
		

	}

	void palindromeNumber(int num) {
		int rev=0;
		int temp=num;
		while(num!=0) {
			int last=num%10;
			rev=(rev*10)+last;
			num=num/10;
		}
		num=temp;
		if(rev==num)
			System.out.println(num+" is Palindrome Number");
		else
			System.out.println(num+" is Not Palindrome Number");
		

	}

	void armstrongNumber(int num) {
		int sum=0;
		int temp=num;
		int count=0;
		
		while(num!=0) {
			count++;
			num=num/10;
			
		}
		num=temp;
		while(num!=0) {
			int last=num%10;
			int power=1;
			
			for(int i=0;i<count;i++) {
				power=power*last;
				
			}
			sum=sum+power;
			num=num/10;
		}
		num=temp;
		if(sum==num)
			System.out.println(num+" is Armstrong Number");
		else
			System.out.println(num+" is Not Armstrong Number");

	}

	void PerfectNumber(int num) {
		
		int sum=0;
		for(int i=1;i<num;i++) {
			if(num%i==0)
				sum=sum+i;
		}
		if(sum==num)
			System.out.println(num+" is Perfect Number");
		else
			System.out.println(num+" is Not Perfect Number");
		
	}
}
