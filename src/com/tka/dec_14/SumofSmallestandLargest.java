package com.tka.dec_14;

public class SumofSmallestandLargest {

	public static void main(String[] args) {
		
            int a[]= {10,20,30,50,44};
		
		int min=a[0];
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]< min)
				min=a[i];
			
			else if(a[i]>max)
				max=a[i];
		}	
				System.out.println("max:"+max);
				System.out.println("min:"+min);
				
				System.out.println("Sum:"+(max+min));
				

	}

}
