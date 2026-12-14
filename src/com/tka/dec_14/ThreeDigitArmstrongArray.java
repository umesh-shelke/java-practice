package com.tka.dec_14;

public class ThreeDigitArmstrongArray {

	public static void main(String[] args) {
		
		int[] a = {100, 153, 200, 370, 371, 407, 500};
		
			for(int i=0;i<a.length;i++) {
				
				int num=a[i];
			      int sum=0;
				while(num!=0) {
					int last=num%10;
					sum=sum+(last*last*last);
					num=num/10;
				}
				if(sum==a[i])
				System.out.println(a[i]+" ");
					
			}

	}

}
