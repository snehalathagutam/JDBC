package com.javaintro;

public class Cricketer {

	int jerseyNo;
	String name;
	int age;
	
	static String country="India";
	static int pincode=500034;
	public static void main(String[] args) {
		
		Cricketer msd=new Cricketer();
		msd.jerseyNo=1;
		msd.name="Mahendra Singh Dhoni";
		msd.age=51;
		
		Cricketer vk=new Cricketer();
		vk.jerseyNo=8;
		vk.name="Virat Kohli";
		vk.age=46;
		
		Cricketer sr=new Cricketer();
		sr.jerseyNo=4;
		sr.name="Suresh Raina";
		sr.age=39;
		
		System.out.println("===Representing Indian Cricket Team Members===");
		System.out.println("Jersey Number:"+msd.jerseyNo);
		System.out.println("Name:"+msd.name);
		System.out.println("Age:"+msd.age);
		System.out.println("Country:"+country);
		System.out.println("Pincode:"+pincode);
		System.out.println("----------------------");
		
		System.out.println("Jersey Number:"+vk.jerseyNo);
		System.out.println("Name:"+vk.name);
		System.out.println("Age:"+vk.age);
		System.out.println("Country:"+country);
		System.out.println("Pincode:"+pincode);
		System.out.println("----------------------");
		
		System.out.println("Jersey Number:"+sr.jerseyNo);
		System.out.println("Name:"+sr.name);
		System.out.println("Age:"+sr.age);
		System.out.println("Country:"+country);
		System.out.println("Pincode:"+pincode);
		System.out.println("----------------------");



	}

}
