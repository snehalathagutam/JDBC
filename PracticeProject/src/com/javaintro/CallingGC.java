package com.javaintro;

public class CallingGC {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize called by GC");
	}

	void meth1()
	{
		CallingGC obj2 = new CallingGC();
	}
	public static void main(String[] args) {
		System.out.println("Main Started..");
		
		CallingGC obj = new CallingGC();
		CallingGC obj1 = new CallingGC();
		
		//Re-assigning the reference variable
		//obj1=obj;
		
		//Nullifying the Object
		//obj=null;
		
		//Object inside Method
		//obj.meth1();
	
		//Anonymous Object
		new CallingGC();
		
		System.gc();
		System.out.println("Main Ended");

	}

}
