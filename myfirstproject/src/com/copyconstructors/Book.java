package com.copyconstructors;

public class Book 
{
	String title;
	String author;
	
	Book()
	{
		
	}
	Book(String title,String author)
	{
		this.title=title;
		this.author=author;
	}
	
	Book(Book b)
	{
		this.title=b.title;
		this.author=b.author;
	}
	void show()
	{
		System.out.println("Book Title:"+title);
		System.out.println("Book Author:"+author);
		System.out.println("======================");
	}

	public static void main(String[] args) {
		Book b1=new Book("Shiva Ravan Yuddam","Balagonda Anjaneyulu ");
		b1.show();
		Book b2=new Book(b1);
		b2.show();
	}

}
