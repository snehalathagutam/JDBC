package com.javaintro;

public class Garbage
{
	protected void finalize()
	{
		System.out.println("Finalize method called by the garbage collector...");
	}

	public static void main(String[] args) {
		Garbage g1 = new Garbage();
		Garbage g2 = new Garbage();
		System.out.println(g1);
		g1 = null;//1st -Nullifying the objects
		System.out.println(g2);
		System.gc();
		g1=new Garbage();
		System.gc();
		
	}

}
