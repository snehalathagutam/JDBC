package com.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeDriver {

	public static void main(String[] args)
	{
		
		Employee e1=new Employee(102,"Abc",900);
		Employee e2=new Employee(103,"Pqr",700);
		Employee e3=new Employee(101,"Mno",1000);
		List<Employee> list =new ArrayList<>();
		list.add(e1);
		list.add(e2);
		list.add(e3);
		
		for(Employee l:list)
		{
			System.out.println(l);
		}
		

	}

}
