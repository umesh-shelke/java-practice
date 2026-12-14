package com.tka.dec_14;

public class Question6 {

	public static void main(String[] args) {
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=3;j++) {
				if(i==1)
				System.out.print((char)(j+64)+" ");
				else if(i==2)
				System.out.print((char)(j+96)+" ");
				else if(i==3)
					System.out.print((char)(j+64+23)+" ");
				else
					System.out.print((char)(j+96+23)+" ");
			}
			System.out.println();
		}

	}

}
