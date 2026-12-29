package com.javaintro;
// Write a Java program to find all factors of a given number.
public class Factorial {

	public static void main(String[] args) {
		int n = 5 ;
		int factorial = 1;
		for (int i=1 ; i<=n ; i++) {
		 factorial=  factorial* i ;
		}
System.out.println("num is "+factorial);
	}

}
