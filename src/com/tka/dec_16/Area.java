package com.tka.dec_16;

public class Area {

	void circleArea(int radius ) {
		double area=3.14*radius*radius;
		System.out.println("Area of Circle:"+area);
		
	}
	
	void rectangleArea(int l,int b) {
		int area=l*b;
		System.out.println("Area of Rectangle:"+area);
	}
	
	void triangleArea(int b,int h) {
		double area=0.5*b*h;
		System.out.println("Area of Triangle:"+area);
	}
	
	void squareArea(int side) {
		int area= side*side;
		System.out.println("Area of Square:"+area);
	}
}
