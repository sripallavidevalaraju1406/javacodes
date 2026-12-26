package com.javaintro;

import java.util.Scanner;

public class Reversestring {

	public static void main(String[] args) { 

		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of the string");
		String stri = sc.next();
		
		
		String reversestri = "" ;
		char ch ; 
		int i ;
		
		for (i=0 ; i<(stri.length()) ; i++) {
			ch = stri.charAt(i);
			reversestri = ch+reversestri ;
			
			
			
		}
		System.out.println("reverse of the string is "+reversestri);
		
		
		
		
		
		
		
		
		
		
	}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	//	Scanner sc = new Scanner(System.in);
	//	System.out.println("enter the string "); 
	//	String str = "" ; 
		//String str = sc.next();
		
		// String reversestr = "" ; 
	//	 char ch ; 
		 
	//	 int i;
	//	 for (i=0 ; i<str.length() ; i++)	{
	//	 ch = str.charAt(i) ; 
//		 reversestr = ch+reversestr ; 
		// }
	//	 System.out.println("Reverse of the String is - "+ reversestr);
//	}

}
