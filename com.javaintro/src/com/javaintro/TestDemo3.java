package com.javaintro;

public class TestDemo3 {

	public static void main(String[] args) {

		System.out.println("main method started ");
		
		// CALLING BY VALUES 
		
		addition( 54432.444443F , 4325556.344F);
		subtraction(343373.99999999999999999 ,45.2F );
		modulus(100, 10.9F);
		division(36.47588833333 ,3336);
		multiplication(3409458473948L , 444444322256L);
		
		System.out.println("main method ended ");

		
	}
	public static void modulus(int a , float d) {
		System.out.println("modulus method called ");
		System.out.println("modulus of a and b "+ a%d );
	}
	
	 public static void addition( float a , float b )
	{
		System.out.println("addition method called ");
		System.out.println("adding a and b "+ (a+b));
	}
	 
	 public static void subtraction( double a , float b ) {
			System.out.println("Subtraction method called");
			System.out.println("Subtracting 2 methods"+(a-b));
	 }

	 
	 public static void multiplication( long a , long b ) {
			System.out.println("Multiplication method called ");
			System.out.println("Multiplying a and b "+ a*b);
			
	 }
	 public static void division( double a , int b ) {
			System.out.println("Division method called ");
			System.out.println("Dividing a and b "+ a/b );
	 }
}

