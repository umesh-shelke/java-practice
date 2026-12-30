package com.tka.dec_30.Person;

public class PersonMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Person p1=new Person("Umesh Shelke",22);
		System.out.println(p1);
		System.out.println("=========================");
		
		Student s1=new Student("Umesh Shelke",22,1735,"Java Full-Stack");
		System.out.println(s1);
		System.out.println("=========================");
		
		Professor pf1=new Professor("Kiran Sir",40,4737,"Computer Science");
		System.out.println(pf1);
		
	}

}
