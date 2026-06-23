package com.java8features;

@FunctionalInterface
interface Lam1 {
	public abstract void num();
}

public class Lamda1 {
	public static void main(String[] args) {
		Lam1 l = () -> {
			System.out.println("My First Lambda Expression...");
		};
		l.num();
	}

}
