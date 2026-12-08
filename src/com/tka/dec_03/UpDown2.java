package com.tka.dec_03;

public class UpDown2 {
public static void main(String[] args) {
	
	int pow=1;
	for(int i=1;i<=4;i++) {
		System.out.print(pow+" ");
		pow=pow*10;
	}
	
	pow=pow/100;
	for(int i=3;i>=1;i--) {
		System.out.print(pow+" ");
		pow=pow/10;
		
	}
}
}
