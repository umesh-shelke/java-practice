package com.tka.dec_17_method_task;

public class MainEvenSquareCube {

	public static void main(String[] args) {
		
		int num=5;
		EvenSquareCube obj=new EvenSquareCube();
		System.out.println("Number:"+num);
		if(num%2==0) {
			System.out.println("Square:"+obj.square(num));
		}
		else 
			System.out.println("Cube:"+obj.cube(obj.square(num),num));

	}

}
