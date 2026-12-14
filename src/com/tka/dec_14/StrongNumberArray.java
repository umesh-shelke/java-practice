package com.tka.dec_14;

public class StrongNumberArray {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 10, 40, 145};
		 
		 for(int i=0;i<a.length;i++) {
				
				int num=a[i];
			      int sum=0;
				while(num!=0) {
					int last=num%10;
					int fact=1;
					
					for(int j=1;j<=last;j++) 
						fact=fact*j;
					
					sum=sum+fact;
					num=num/10;
				}
					
				if(sum==a[i])
				System.out.println(a[i]+" ");
					
			}
		 

	}

}
