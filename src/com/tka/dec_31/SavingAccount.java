package com.tka.dec_31;

public class SavingAccount extends Account {

	int min_balance=1000;
	
	public SavingAccount() {
		// TODO Auto-generated constructor stub
	}

	public SavingAccount(int accno, String name, double balance) {
		super(accno,name,balance);
			
	}
	
	void deposit(double amount) {
	     super.balance=super.balance+amount;
	     System.out.println(amount+" Deposited Successfully");
			System.out.println("Total amount:"+super.balance);
	     
	}
	
	void withdraw(double amount) {
		if((super.balance-amount)>min_balance) {
		this.balance=this.balance-amount;
		System.out.println(amount+" Withdrawn Successfully");
		System.out.println("Total amount:"+super.balance);
		}
		
		else if(amount>super.balance)
			System.out.println("Insufficient Amount");
		else
			System.out.println("Something Went Wrong!!");
	}

	@Override
	public String toString() {
		return "SavingAccount [accno=" + accno + ", name=" + name + ", balance=" + balance + ", min_balance="
				+ min_balance + "]";
	}
	
	
	
}
