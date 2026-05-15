package com.javaintro;

public class Test1_Debug {
	static void meth1() {
		System.out.println("Inside meth1");
	}

	static void meth2() {
		System.out.println("Inside meth2");
	}

	static void meth3() {
		char c = 650;
		meth2();
		System.out.println(c);
	}

	public static void main(String[] args) {
		System.out.println("Main Started");
		meth3();
//		new Test1_Debug().meth2();
//		System.out.println("Main ended");

	}

}
//o/p=   0 and 3
//public class Main {
//    static void show(int... x) {
//        System.out.println(x.length);
//    }
//
//    public static void main(String[] args) {
//        show();
//        show(1,2,3);
//    }
//}


//
//
//static void test(int a) {}
//static int test(int a) { return a; }
