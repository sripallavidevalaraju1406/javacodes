package com.javaintro;

public class TestDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method started");
		
		TestDemo1 t  = new TestDemo1();
		
		TestDemo1.Hello() ;
		TestDemo1.Welcome();
		
		
		
		System.out.println("main method ended"); 
		
		

	}
	
	public static void Hello()
	{
		System.out.println("Hello method");
		
		return ; 
	}
	
	public static void Welcome() 
	{
		System.out.println("Welcome  method");
		return ; 
	}

}
