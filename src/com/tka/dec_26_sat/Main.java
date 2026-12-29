package com.tka.dec_26_sat;
import java.util.*;


class PrimeArray{
int[] arr = new int[5];
int i;

void isPrime(int num){


int count=0;

    for(int j=1;j<=num;j++){
        if(num%j==0)
        count++;
       
    }
        
    if(count==2) {
    arr[i]=num;
        i++;
    }
    
}
     
void printArray(){
	System.out.print("Array: ");
    for(int k=0;k<arr.length;k++){
    	if(arr[k]!=0)
        System.out.print(arr[k]+" ");
    }
}

}

public class Main {
    public static void main(String[] args) {
        // write your code here
    	 PrimeArray obj =new PrimeArray();
    	Scanner sc=new Scanner(System.in);
    	int num = 0;
    	
		for(int i=0;i<arr.length;i++) {
			System.out.println("\nEnter Number:");
	    	num=sc.nextInt();
	    	obj.isPrime(num);
	    	obj.printArray();
		}
			
		
		
  

    }
}

