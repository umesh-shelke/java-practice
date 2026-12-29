package com.tka.dec_28;

public class BankApp {

	public static void main(String[] args) {
		
		Account a1=new Account(1111,"Umesh Shelke",22,5000);
		System.out.println(a1);
		a1.setAccNo(75866);
		System.out.println(a1.getAccNo());
		a1.setName("Aditya");
		System.out.println(a1.getName());
		a1.setAge(21);
		System.out.println(a1.getAge());
		a1.setBalance(3999);
		System.out.println(a1.getBalance());
	
	    System.out.println(a1);

	}

}
