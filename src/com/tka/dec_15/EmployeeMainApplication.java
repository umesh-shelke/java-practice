package com.tka.dec_15;

public class EmployeeMainApplication {

	public static void main(String[] args) {
		
       System.out.println("www.infosys.com/careers");
       
       Employee e1=new Employee();
       
       e1.eid=4567;
       e1.ename="Sunder Pichai";
       e1.salary=190000;
       e1.company="Google";
       
       System.out.println("------Employee Details ------");
		System.out.println("Employee Id :"+e1.eid);
		System.out.println("Employee Name :"+e1.ename);
		System.out.println("Employee Salary :"+e1.salary);
		System.out.println("Employee Company :"+e1.company);
       
       
       

	}

}
