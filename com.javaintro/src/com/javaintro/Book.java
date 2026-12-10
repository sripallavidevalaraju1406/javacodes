package com.javaintro;

public class Book {
	
	

	String title ; 
	double price ; 
	
	Book ( String title , double price ) {
		this.title = title ; 
		this.price = price ; 
	}
	
	
	void display()
	{
		
		System.out.println("title of the book id = "+title) ; 
		System.out.println("price of the book is = "+price);
	}
	
	public static void main(String[] args) {
		
		
		 Book b1 = new Book("OOPS" , 100.0) ; 
		 Book b2 = new Book("JAVA PROGRAMMING" , 2345) ;
		 Book b3 = new Book("JAVA DATABASE FUNDAMENTALS - JDBC" , 3412) ; 
		 Book b4 = new Book("MY SQL" , 5434); 
		 Book b5 = new Book ("SpringBoot" , 4323) ;
		 
		b1.display() ;
		b5.display();
		b2.display(); 
		b3.display() ;
		b4.display();
		
		
		

	}

}
