package com.tka.dec_11;

public class Pattern8 {
public static void main(String[] args) {
	for(int i=1;i<=3;i++) {
		for(int j=1;j<=9;j++) {
			if(j>=4 && j<=6)
			System.out.print("* ");
			else
			System.out.print(j+" ");
			
		}
		System.out.println();
	}
}
}
