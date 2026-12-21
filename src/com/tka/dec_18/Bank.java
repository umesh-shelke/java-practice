package com.tka.dec_18;

public class Bank {

	int cid;
	int acc_no;
	String cname;
	String type;
	double balance;
	
	void createAccount(int cid,int acc_no,String cname,String type,double balance){
		
		this.cid=cid;
		this.acc_no=acc_no;
		this.cname=cname;
		this.type=type;
		this.balance=balance;
		System.out.println("-----Account Created Successfully----");
	}
	
	void showAccInfo() {
		System.out.println("Customer Id:"+this.cid);
		System.out.println("Customer Acc No.:"+this.acc_no);
		System.out.println("Customer Name:"+this.cname);
		System.out.println("Customer Acc Type:"+this.type);
		System.out.println("Customer acc Balance:"+this.balance);
		
	}
	
	
	
}
