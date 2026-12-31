package com.tka.dec_31;

public class BankAppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome To SBI");
		Account a1=new Account(1234,"Umesh Shelke",2000);
		a1.deposit(1000);
		a1.withdraw(500);
		System.out.println(a1);
		System.out.println("=========================");
		System.out.println("------Savings Acount--------");
		SavingAccount sa1=new SavingAccount(5678,"Aditya",4000);
		sa1.deposit(2000);
		sa1.withdraw(2000);
		System.out.println(sa1);
		System.out.println("=========================");
		System.out.println("------Salary Acount--------");
		SalaryAccount ss1=new SalaryAccount(9101,"Aditya Chavan",6000);
		ss1.deposit(1000);
		ss1.withdraw(5000);
		System.out.println(ss1);
		System.out.println("=========================");
		System.out.println("------Current Acount--------");
		CurrentAccount ca1=new CurrentAccount(1112,"Aditya Lahane",3000);
		ca1.deposit(2000);
		ca1.withdraw(7000);
		System.out.println(ca1);
		System.out.println("=========================");
	}

}
