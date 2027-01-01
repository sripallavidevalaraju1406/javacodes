package com.javaintro;

import java.util.Scanner;

public class Factfor_loop {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value");
		long n = sc.nextLong();
		
		long factorailNumber= fact(n);
		System.out.println("factorail of the number is "+factorailNumber);

	}
	
	static long fact(long n) {
		long f =1 ;
		for (long i=1 ; i<=n ; i++) {
			f = f*i ; 
		}
		return f ; 
	}

}
