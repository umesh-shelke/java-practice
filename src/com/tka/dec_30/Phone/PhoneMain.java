package com.tka.dec_30.Phone;

public class PhoneMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Phone p1=new Phone(325,"Narzo 50 4G",11000);
		System.out.println(p1);
		System.out.println("====================");
		Smartphone s1=new Smartphone(3998,"RMX3998",12000,6,128);
		System.out.println(s1);
		s1.browse();
		System.out.println("====================");
		Mobile m1=new Mobile(1562,"Guru",12000,"Samsung",1);
		System.out.println(m1);
		m1.call();
		System.out.println("====================");
		LandLine l1=new LandLine(11,"tataTelephone",5000,"Tata");	
		System.out.println(l1);
		l1.ring();
		
	}

}
