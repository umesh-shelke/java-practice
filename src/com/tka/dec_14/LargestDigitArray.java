package com.tka.dec_14;

public class LargestDigitArray {

	public static void main(String[] args) {
		
    int a[]= {1,101,22,312,743,548};
		
		for(int i=0;i<a.length;i++) {
			
			int num=a[i];
		      int max=0;
			while(num!=0) {
				int last=num%10;
				if(last>max)
					max=last;
				num=num/10;
			}
			
			System.out.println(max+" ");
				
		}

	}

}
