package com.oops.bankingproject;

public class PersonalLoan extends Loan {
	
	void personalLoanDocInfo()
	{
		System.out.println("All documents are submitted Successfully...");
	}
	public static void main(String[] args) {
		System.out.println("Welcome to Loan Application");
		PersonalLoan p = new PersonalLoan();
		int cibil = p.getCibilScore();
		int age = p.getCustomerAge();
		double sal = p.getCustomerSalary();

		if (cibil > 500 && age > 25 && sal > 20000 && p.isValidPhone() && p.isValidAadhar() && p.isValidPan()) {
			System.out.println("Congratulations Your loan is approved...");
			System.out.println("Your rate of Interest:"+p.getRateOfInterest());
			System.out.println("Confirm your address Details here...");
			p.getCustomerAddress();
			p.personalLoanDocInfo();
		} else {
			System.out.println("Sorry your loan is Rejected..");
		}

	}

}
