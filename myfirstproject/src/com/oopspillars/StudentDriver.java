package com.oopspillars;

public class StudentDriver {

	public static void main(String[] args) {
		Student s1 = new Student();
		
		s1.setSid(121);
		System.out.println("Student id:"+s1.getSid());
		
		
		s1.setSname("Srikanth");
		System.out.println("Student Name:"+s1.getSname());
		
		s1.setMarks(5);
		System.out.println("Marks:"+s1.getMarks());

	}

}
