package com.tka.dec_30;

public class Borrower  extends Depositor{

	
	int loan_no;
	double loan_amt;
	
	
	public Borrower() {
		// TODO Auto-generated constructor stub
	}


	public Borrower(String name, long phone_number,long accno, double balance,int loan_no, double loan_amt) {
		super(name,phone_number,accno,balance);
		this.loan_no = loan_no;
		this.loan_amt = loan_amt;
	}


	@Override
	public String toString() {
		return "Borrower [accno=" + accno + ", balance=" + balance + ", name=" + name + ", phone_number=" + phone_number
				+ ", loan_no=" + loan_no + ", loan_amt=" + loan_amt;
	}
	
	
}
