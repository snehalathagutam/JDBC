package com.labpractice;

public class EmployeeSalary {
	double sal=30000;
	double pf;
	double allowance=100*30;
	double netSalary;
	
	void salaryDetails()
	{
		pf=sal*0.12;
		netSalary=sal+allowance-pf;
		
		System.out.println("Employee Salary Details");
		System.out.println("===================");
		System.out.println("Basic Salary:"+sal);
		System.out.println("Daily allowances:"+allowance);
		System.out.println("Pf Deduction:"+pf);
		System.out.println("Net salary:"+netSalary);
	}
	
	

	public static void main(String[] args) {
      EmployeeSalary obj=new EmployeeSalary();
      obj.salaryDetails();
	}

}
