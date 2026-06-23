package com.collections1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
	int id;String name;
	int marks;
	public Student(int id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
}
public class Comparator_Demo {
	public static void main(String[] args) {
		
		Student s1=new Student(2,"Latha",90);
		Student s2=new Student(3,"Zebra",89);
		Student s3=new Student(1,"Beer",78);
		
		List<Student> li=new ArrayList<>();
		li.add(s1);
		li.add(s2);
		li.add(s3);
		System.out.println("Before");
		for(Student l1:li) {
			
			System.out.println(l1);
		}
		
		Comparator<Student> c=new Comparator<>(){

			@Override
			public int compare(Student o1, Student o2) {
//				if(o1.id<o2.id)
//				{
//					return -1;
//				}
//				else if(o1.id>o2.id) {
//					return 1;
//				}
				
				return -o1.name.compareTo(o2.name);
				//return 0;
			}
			
		};
		
		Collections.sort(li,c);
for(Student l1:li) {
			
			System.out.println(l1);
		}
				
	}

}
