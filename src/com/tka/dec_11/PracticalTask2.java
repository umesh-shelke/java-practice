package com.tka.dec_11;

public class PracticalTask2 {
	public static void main(String[] args) {

	   
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 6; j++) {
				
				 if(i==2 && j==5)
					  System.out.print("$ ");
				 else if(j>=4)
				  System.out.print("* ");
				  
				  else
				  System.out.print(j+" ");
				  
			}
			System.out.println();
		}
	}
}
