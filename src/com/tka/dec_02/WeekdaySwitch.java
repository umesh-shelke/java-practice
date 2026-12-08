package com.tka.dec_02;

public class WeekdaySwitch {
	public static void main(String[] args) {
		int input = 2;
		switch (input) {
		case 1:
			System.out.println("Monday");
			break;

		case 2:
			System.out.println("Tuesday");
			break;

		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thurday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		case 10:
			System.out.println("Not a valid weekday");
			break;

		}
	}
}
