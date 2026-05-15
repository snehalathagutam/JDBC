package com.copyconstructors;

class Books {

	int id;
	String name;
	double price;
	Author author;

	public Books(int id, String name, double price, Author author) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.author = author;
	}
	public Books(Books b)
	{
		this.id=b.id;
		this.name=b.name;
		this.price=b.price;
		this.author=new Author(b.author);
	}

}
 
class Author {
	String name;
	

	public Author(String name) {
		this.name = name;
	}
	public Author(Author author)
	{
		this.name=author.name;
	}

}

public class DeepCopy {

	public static void main(String[] args) {
		Author a=new Author("Swami Viveka Nanda..");
		Books b1=new Books(101,"To The Brave Youth..",500.00,a);
		
		Books b2=new Books(b1);
		b2.id=102;
		b2.author.name="SVk";
		System.out.println("Book 1 details...");
		System.out.println("===================");
		System.out.println("Book id:"+b1.id);
		System.out.println("Book name:"+b1.name);
		System.out.println("Book Price:"+b1.price);
		System.out.println("Author:"+b1.author.name);
	
		System.out.println("===================");
		System.out.println("Book 2 details...");
		System.out.println("===================");
		System.out.println("Book id:"+b2.id);
		System.out.println("Book name:"+b2.name);
		System.out.println("Book Price:"+b2.price);
		System.out.println("Author:"+b2.author.name);
		
		
		
	}
}
