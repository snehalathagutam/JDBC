package com.opps;

class Studentt {
	int id;
	String name;
	Addresss add;

	Studentt(int id, String name, Addresss add) {
		this.id = id;
		this.name = name;
		this.add = add;
	}
	
	public Studentt(Studentt stu)
	{
		this.id=stu.id;
		this.name=stu.name;
		this.add=new Addresss(stu.add);
	}
}

class Addresss {
	String city;

	public Addresss(String city) {
		this.city = city;
	}
	public Addresss(Addresss add)
	{
		this.city=add.city;
	}
}

public class DeepCopy {

	public static void main(String[] args) {

		Addresss a = new Addresss("Hyd");
		Studentt s1 = new Studentt(1, "Laxmi", a);
		Studentt s2 = new Studentt(s1);
		s1.name="Sneha";
		
		s2.add.city="BNG";
		s1.add.city="TS";
		System.out.println("Student 1 details...........");
		System.out.println("Name:" + s1.name);
		System.out.println("Id:" + s1.id);
		System.out.println("Addresss:" + s1.add.city);
		System.out.println("Student 2 details...........");
		System.out.println("Name:" + s2.name);
		System.out.println("Id:" + s2.id);
		System.out.println("Addresss:" + s2.add.city);

	}

}
