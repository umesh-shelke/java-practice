package com.tka.dec_30;

public class Depositor  extends Customer{

	long accno;
	double balance;
	
	
	public Depositor() {
		// TODO Auto-generated constructor stub
	}


	public Depositor(String name, long phone_number,long accno, double balance) {
		super(name,phone_number);
		this.accno = accno;
		this.balance = balance;
		
	}


	@Override
	public String toString() {
		return "Depositor [name=" + name + ", phone_number=" + phone_number + ", accno=" + accno + ", balance="
				+ balance;
	}


	
	
	
}
