package com.javaintro;

public class Wrapperobj {

	public static void main(String[] args) {
		
		
		//wrapper obj - primitve data types in form of obj 

		Byte b = 10;
		Short s = 11 ; 
		Long L = 34522l ; 
		Character c = 'A' ; 
		Integer i = 33 ; 
		float f = 34.3f;
		Double d = 33.22 ; 
		Boolean  bb = true ; 
		
		// CONVERTING WRAPPER INTO PRIMITVE DATA TYPES 
		
		
		byte b1 = b ;
		short s1 = s ; 
		long l1 = L ;
		char c1 = c ;
		int i1 = i;
		float f2 = f ;
		double d1= d ;
		boolean bb1 = bb ;
		
		
		System.out.println("byte = "+b1);
		System.out.println("short = "+s1);
		System.out.println("long = "+l1);
		System.out.println("char  = "+c1);
		System.out.println("int = "+i1);
		System.out.println("float = "+f2);
		System.out.println("double  = "+d1);
		System.out.println("boolean = "+bb1);
		
		
	}

}
