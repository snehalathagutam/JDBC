package com.javaconstructors;

public class Movie {
	String director;
	String producer;
	String hero;
	String heroine;
	String name;
	double budzet;

	// Copy constructor & Constructor Chaining

	Movie() {
		this("unknown", "unknown");
	}

	Movie(String director, String producer) {
		this(null, "unknown", "unknown");
	}

	Movie(Movie m, String hero, String heroine) {
		this(m, "unknown", 0);
	}

	Movie(Movie m, String name, double budzet) {
		this.director = m.director;
		this.producer = m.producer;
		this.hero = m.hero;
		this.heroine = m.heroine;
		this.name = name;
		this.budzet = budzet;
	}

	
	void show() {
		System.out.println("Director:" + director);
		System.out.println("Producer:" + producer);
		System.out.println("Hero    :" + hero);
		System.out.println("Heroine :" + heroine);
		System.out.println("Name    :" + name);
		System.out.println("Budzet  :" + budzet);
		System.out.println("=========================");
	}

	public static void main(String[] args) {
		Movie m1 = new Movie();
		m1.show();
		Movie m2 = new Movie("Gutam Murali Prasad", "P.Veera Reddy");
		m2.show();
		Movie m3 = new Movie(m2, "Pavan", "Sravani");
		m3.show();
		Movie m4 = new Movie(m3, "MeraDosth", 19589000.0);
		m4.show();

	}

}

//Copy Constructor & Multiple Initializations are there
//	Movie()
//	{
//		System.out.println("Movie no-Arg Constructor executed...");
//	}
//	Movie(String director,String producer)
//	{
//		this.director=director;
//		this.producer=producer;
//		System.out.println("Two Parameters constructor executed");
//	}
//	Movie(Movie m,String hero,String heroine)
//	{
//		this.director=m.director;
//		this.producer=m.producer;
//		this.hero=hero;
//		this.heroine=heroine;
//		System.out.println("Three Parameters Constructor executed");
//	}
//	Movie(Movie m,String name,double budzet)
//	{
//		this.director=m.director;
//		this.producer=m.producer;
//		this.hero=m.hero;
//		this.heroine=m.heroine;
//		this.name=name;
//		this.budzet=budzet;
//		System.out.println("All Parameters constructor executed...");
//	}

