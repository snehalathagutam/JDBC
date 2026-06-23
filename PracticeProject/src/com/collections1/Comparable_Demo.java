package com.collections1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {
	int id;
	String name;
	double sal;
	
	public Employee(int id,String name,double sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
	}

	public int compareTo(Employee o)
	{
//		if(this.id<o.id)
//		{
//			return -1;
//		}
//		else if(this.id>o.id)
//		{
//			return 1;
//			
//		}
		return -this.name.compareTo(o.name);
		
		//return 0;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	
}
public class Comparable_Demo 
{
	public static void main(String[] args) {
		Employee e1=new Employee(103,"Sneha",78000);
		Employee e2=new Employee(101,"Anu",56000);
		
		List<Employee> li=new ArrayList<>();
		li.add(e1);
		li.add(e2);
		System.out.println(li);
		
		Collections.sort(li);
		for(Employee l:li)
		{
			System.out.println(l);
		}
		
	}

}
