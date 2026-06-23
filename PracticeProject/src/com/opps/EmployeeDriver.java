package com.opps;

public class EmployeeDriver {

	public static void main(String[] args) {
		Employee e = new Employee();
		e.setEid(101);
		e.setEname("Sneha");
		e.setEsal(40000);
		System.out.println(e.getEid());
		System.out.println(e.getEname());
		System.out.println(e.getEsal());

	}

}
