package com.tka.dec_31;

public class Account {

	int accno;
	String name;
	double balance;
	
	
	public Account() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Account(int accno, String name, double balance) {
		super();
		this.accno = accno;
		this.name = name;
		this.balance = balance;
	}



	void deposit(double amount) {
		if(amount>0)
		this.balance=this.balance+amount;
	}
	
	void withdraw(double amount) {
		if(amount>balance) {
			System.out.println("Insufficient Balance!!");
		}
		else {
		this.balance=this.balance-amount;
		System.out.println(amount+" Withdrawn Successfully");
		System.out.println("Total amount:"+this.balance);
	}

		
	}


	@Override
	public String toString() {
		return "Account [accno=" + accno + ", name=" + name + ", balance=" + balance + "]";
	}
	
	
	
	
}
