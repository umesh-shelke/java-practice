package com.tka.dec_14;
import java.util.Scanner;

public class SecondArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		int b[]=new int[5];
		
		for(int i=0;i<a.length;i++) {
			System.out.println("Enter Element: "+i);
			int num=sc.nextInt();
			a[i]=num;
		}
		
		for(int i=0;i<b.length;i++) {
			b[i]=a[i];
		}
		
		for(int i=0;i<b.length;i++) {
			System.out.print(b[i]+" ");
		}
		
		sc.close();
		

	}

}
