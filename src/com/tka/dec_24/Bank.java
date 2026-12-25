package com.tka.dec_24;

public class Bank {

	int id;
	String name;
	long acc_no;
	String type;
	double balance;
	
	
	Bank(){}
	
	Bank(int id,String name,long acc_no,String type,double balance){
		this.id=id;
		this.name=name;
		this.acc_no=acc_no;
		this.type=type;
		this.balance=balance;
		
	}

	@Override
	public String toString() {
		return "Bank [id=" + id + ", name=" + name + ", acc_no=" + acc_no + ", type=" + type + ", balance=" + balance
				+ "]";
	}
	
	
}
