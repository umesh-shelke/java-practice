package com.tka.dec_18;

public class BankMain {

	public static void main(String[] args) {
		
		Bank c1=new Bank();
		c1.createAccount(1, 1245, "Umesh Shelke", "Savings", 1000);
		c1.showAccInfo();
	}

}
