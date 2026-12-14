package com.tka.dec_14;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		
		for(int i=0;i<a.length;i++) {
			System.out.println("Enter Element: "+i);
			int num=sc.nextInt();
			a[i]=num;
		}
		
		for(int i=4;i>=0;i--) {
			System.out.print(a[i]+" ");
		}
		
		sc.close();
		

	}

}
