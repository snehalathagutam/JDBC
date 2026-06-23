package com.controlstatements;

import java.util.Scanner;

public class WeekDays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find the day");
		String n = sc.next();
		n= n.toLowerCase();
		switch (n) {
		case "mon" -> System.out.println("Monday");
		case "tue" -> System.out.println("Tuesday");
		case "wed" -> System.out.println("Wednesday");
		case "thu" -> System.out.println("Thursday");
		case "fri" -> System.out.println("Friday");
		case "sat" -> System.out.println("Saturday");
		case "sun" -> System.out.println("Sunday");
		default -> System.out.println("Invalid Day");
		}
		
	}

}
