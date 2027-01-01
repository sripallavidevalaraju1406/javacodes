package com.javaintro;

import java.util.Scanner;

public class Fact {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		
		int factorialNumber = fact(n);
		System.out.println("factorial of the number"+factorialNumber);
	}
	
	static int fact(int n) {
		int f=1;
		for(int i=1 ; i<=n ; i++) {
			
			f= f*i;
					
		}
		return f ; 
	}
	
	
	
}
