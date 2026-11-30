package com.javaintro;

public class caliculator {

		int a = 4;
		int b = 8 ; 
	

	public static void main(String[] args) {

	
		caliculator obj = new caliculator(); 
		
		obj.addition();
		obj.subtraction();
		obj.multiplication();
		obj.division();
	
	
	}
	
	static 
	{
		System.out.println("--- STARTING THE PROGRAM --- ");
		}
	void addition() {
		System.out.println("a +b  = "+ (a+b) ) ; 
		
		}
	
	void subtraction() 
	{
		
		System.out.println("a - b = "+ (a - b) ) ;
	}
	
	void multiplication() 
	{
		System.out.println("a * b = "+ (a*b)) ;
	}
	
	void division()
	{
		System.out.println("a % b = "+( a%b)) ;
	}
}
