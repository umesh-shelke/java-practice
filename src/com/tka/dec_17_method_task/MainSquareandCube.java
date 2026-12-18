package com.tka.dec_17_method_task;

public class MainSquareandCube {

	public static void main(String[] args) {
		
		int num=3;
		System.out.println("Number:"+num);
		
		SquareandCube obj=new SquareandCube();
		int res=obj.square(num);
		
		System.out.println("Square:"+res);
		
		obj.cube(res, num);
		

	}

}
