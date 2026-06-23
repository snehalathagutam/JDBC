package com.java8features;

import java.util.function.Consumer;
import java.util.function.Predicate;

class Student {
	int marks;
	String name;

	public Student(int marks ,String name) {
		super();
		this.marks = marks;
		this.name=name;
	}

}

public class Testpf4 {


	public static void main(String[] args) {
		Student s1 = new Student(100,"Abc");
		Student s2 = new Student(60,"Pqr");
		Student s3 = new Student(50,"xyz");
		Student s4 = new Student(90,"mno");
		
		Student[] stu=new Student[10];
		stu[0]=s1;
		stu[1]=s2;
		stu[2]=s3;
		stu[3]=s4;
		
		Predicate<Student> p1=(st)->st.marks>90;
		Consumer<Student> c1=(s)->{
			System.out.println(s.name);
			//System.out.println(p1.apply(stu));
		};
		
	}
	
	
	
}
