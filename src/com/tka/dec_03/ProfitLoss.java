package com.tka.dec_03;
import java.util.Scanner;
public class ProfitLoss {
public static void main(String[] args) {

	Scanner sc = new Scanner(System.in);

	System.out.print("Enter Selling price:");
	int sp = sc.nextInt();
	System.out.print("Enter cost price:");
	int cp = sc.nextInt();
	
	if(sp>cp)
		System.out.println("Profit :"+(sp-cp));
	else if(cp>sp)
		System.out.println("Loss:"+(cp-sp));
	else
		System.out.println("No Profit No Loss");
 
	


	sc.close();
	

	
	}
}
