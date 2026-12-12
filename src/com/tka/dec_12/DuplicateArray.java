package com.tka.dec_12;

public class DuplicateArray {

	public static void main(String[] args) {
		int[] num = new int[5]; 
		num[0]=10;
		num[1]=5;
		num[2]=2;
		num[3]=1;
		num[4]=5;
		int num2[]=new int[5];
		int count=0;
		for(int i=0;i<num.length;i++) {
			for(int j=0;j<i;j++) {
				if(num[i]==num[j])
					num[i]=num2[i];
			}
			
			for(int k=0;k<5;k++) {
				System.out.println(num2[k]+" ");
			}
			
		}

	}

}
