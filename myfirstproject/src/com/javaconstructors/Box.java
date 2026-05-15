package com.javaconstructors;

public class Box 
{
	double length;
	double width;
	double height;
	Box()
	{
		this(100,50,80);
		System.out.println("Default constructor is executed..");
	}
	Box(double length,double width,double height)
	{
		this.length=length;
		this.width=width;
		this.height=height;
		
	}
	void show()
	{
		System.out.println("Length:"+length	);
		System.out.println("Width:"+width);
		System.out.println("Height:"+height);
	}

	public static void main(String[] args) {
		Box b=new Box();
		b.show();

	}

}
