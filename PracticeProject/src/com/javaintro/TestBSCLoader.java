package com.javaintro;

public class TestBSCLoader {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Main Started...");
		Class.forName("com.javaintro.Cricketer");
		Class.forName("java.lang.String");
		Class.forName("java.lang.System");
		Class.forName("java.lang.Object");
		Class.forName("java.io.PrintStream");
		System.out.println("Main Ended");
	}

}
