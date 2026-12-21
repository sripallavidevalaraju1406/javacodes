package com.javaintro;
import java.util.Scanner; 
// Store a hardcoded string "Java123". 
//Take a string input and print "Access Granted" if both strings match.
public class Access {

	public static void main(String[] args) {

		String s = "Java123" ;
		Scanner sc = new Scanner(System.in) ; 
		System.out.println("give a input String "); 
		String st = sc.next();
		
		if (  s.equals (st) ) {
			System.out.println("ACCESS GRANTED");
			
		}
		else {
			System.out.println("ACCESS DENIED");
		}
	}

}
