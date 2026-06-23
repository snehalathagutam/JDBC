package com.collections;

//Comparable example
public class Mobile implements Comparable<Mobile> {

	String name;
	@Override
	public String toString() {
		return "Mobile [name=" + name + ", color=" + color + ", price=" + price + "]";
	}

	String color;
	double price;

	public Mobile(String name, String color, double price) {
		super();
		this.name = name;
		this.color = color;
		this.price = price;
	}

	@Override
	public int compareTo(Mobile m) {
		if (this.price < m.price) {
			return -1;
		} else if (this.price > m.price) {
			return 1;
		}
		return 0;
	}

}
