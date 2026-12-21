package com.javaintro;
import java.util.Scanner ; 
// Given an integer, print "Even" if it is divisible by 2 else print "odd"
public class Evenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a ; 
		Scanner sc = new Scanner(System.in); 
		System.out.println("enter value")	;
		a = sc.nextInt();
	 
		if (a%2 == 0 ) {
			System.out.println(" EVEN value")	; 

		}
		else {
			System.out.println("ODD")	; 

		}
	}

}
