package com.copyconstructors;

public class Faculty
{
	
	static Faculty f;
	int id;
	String name;
	String branch;
	double sal;
	
	Faculty()
	{
		this(0,"unknown");
		//System.out.println("Faculty no arg constructor executed....");
	}
	
	Faculty(int id,String name)
	{
		this(id,name,"unknown",0.0);
	}
	
	Faculty(String branch,double sal)
	{
		this(0,"unknown",branch,sal);
	}
	
	Faculty(int id,String name,String branch,double sal)
	{
		
		//this(new Faculty());
		this.id=id;
		this.name=name;
		this.branch=branch;
		this.sal=sal;
	}
	Faculty(Faculty f)
	{
//		id=f.id;
//		name=f.name;
//		branch=f.branch;
//		sal=f.sal;
		
		this(f.id,f.name,f.branch,f.sal);
	}
	
	void show()
	{
		System.out.println("Id:"+id);
		System.out.println("Name:"+name);
		System.out.println("Branch:"+branch);
		System.out.println("Salary:"+sal);
	}

	public static void main(String[] args) {
		Faculty f=new Faculty(121,"Srikanth","JFS",150000);
		f.show();
		Faculty f1=new Faculty(f);
		f1.id=131;
		f1.name="Vishwanath";
		f1.sal=200000;
		f1.show();
	}

}
