package com.casestudy;

import java.util.Scanner;

public class Student {
	int sid;
	String sname;

	static Scanner sc = new Scanner(System.in);

	Student() {
		System.out.println("Student Id:" );
		sid=sc.nextInt();
		System.out.println("Student Name:");
		sc.nextLine();
		String sname=sc.nextLine();
		System.out.println("===========");
		System.out.println("Enter marks:");
		System.out.println("Telugu:");
		int telugu = sc.nextInt();
		System.out.println("English:");
		int english = sc.nextInt();
		System.out.println("Science:");
		int science = sc.nextInt();
		System.out.println("Social:");
		int social = sc.nextInt();
		System.out.println("Maths:");
		int maths = sc.nextInt();
		double percentage = calculatingPercentage(telugu, english, science, social, maths);
		System.out.println("Percentage:" + percentage);
		System.out.println("============================");
	}

//	public Student(int sid, String sname) {
//		System.out.println("Parameterized constructor executed...");
//		this.sid = sid;
//		this.sname = sname;
//
//		this();
//	}

	static double calculatingPercentage(int tel, int eng, int sci, int soc, int math) {
		int totalMarks = tel + eng + sci + soc + math;
		double percentage = (totalMarks * 100 / 500);
		System.out.println("Total Marks:" + totalMarks);
		return percentage;
	}

	public static void main(String[] args) {

		Student s1 = new Student();
//		System.out.println();
//		s1.sid=sc.nextInt();
//		s1.sname=sc.nextLine();

		Student s2 = new Student();

	}
}
