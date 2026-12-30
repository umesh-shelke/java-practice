package com.tka.dec_30;

public class BankAppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Welcome To SBI");
		
	Customer c1 =	new Customer("Umesh Shelke",9284666587L);
	System.out.println("Customer Details:");
		System.out.println(c1);
		System.out.println("=============================");
		Depositor d1=new Depositor("Umesh Shelke",9284666587L,123455,50000);
		System.out.println("Depositor Details:");
		System.out.println(d1);
		System.out.println("=============================");
		
		Borrower b1=new Borrower("Umesh Shelke",9284666587L,123455,50000,5645,1000000);
		System.out.println("Borrower Details:");
		System.out.println(b1);
	}

}
