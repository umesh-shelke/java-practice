package com.tka.dec_10;

public class Armstrong1to10000 {
public static void main(String[] args) {
	for(int num=1;num<=10000;num++) {
		
	
	int temp=num;
	long sum=0;
	int count=0;
	
	//counter
	while (temp!= 0) {
        count++;
        temp =temp/10;
    }
	
	  temp=num;
	while(temp!=0) {
		int last=temp%10;
		
		sum=sum+ (int) Math.pow(last, count);
		temp=temp/10;
	}
	
	
	  if (sum == num)
          System.out.println(num);
     
	}
	
	
}
}
