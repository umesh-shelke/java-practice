package com.tka.dec_04;

public class Series9 {

	public static void main(String[] args) {
		 // +5  +7  +9   +11 + 13 .....
		//5  10  17  26  37  50  65  82  101  122
		int a=5;
		int b=5;
		for (int i=1;i<=10;i++) {
			System.out.print(a+" ");
			a=a+b;
			b=b+2;
		}
	}

}
