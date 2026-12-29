package com.tka.dec_28;

public class Account {

	private int accno;
	private String name;
	private int age;
	private double balance;
	
	public Account() {}

	public Account(int accno,String name,int age,double balance) {
		this.accno=accno;
		this.name=name;
		this.age=age;
		this.balance=balance;
		
		
	}
	//Account Number
	public void setAccNo(int accno) {
		if(accno>0) {
			this.accno=accno;
			System.out.println(accno+" Account Number Updated Successfully!");
		}
		else 
			System.out.println(accno+ " Invalid Account Number!!!");
		
	}
	
	public int getAccNo() {
		return accno;
	}
	
	//name
		public void setName(String name) {
			if(name!=null) {
				this.name=name;
				System.out.println(name+" Name Updated Successfully!");
			}
			else 
				System.out.println(name+ " Invalid Name!!!");
			
		}
		
		public String getName() {
			return name;
		}
		
		// age 
		public void setAge(int age) {
			if(age>0 && age<150) {
				this.age=age;
				System.out.println(age+" Age Updated Successfully!");
			}
			else 
				System.out.println(age+ " Invalid Age!!!");
			
		}
		
		public int getAge() {
			return age;
		}

	//balance;
	public void setBalance(double balance) {
		if(balance>0) {
			this.balance=balance;
			System.out.println(balance+" Balance Updated Successfully!");
		}
		else 
			System.out.println(balance+ " Invalid Balance!!!");
		
	}
	
	public double getBalance() {
		return balance;
	}
	
	
	public String toString() {
		return "Account [accno=" + accno + ", name=" + name + ", age=" + age + ", balance=" + balance + "]";
	}
	
	
	
	
}
