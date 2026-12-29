package com.javaintro;

import java.util.Scanner;

// Write a Java program to print the Fibonacci series up to N terms.  12358
public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("");
		int n = sc.nextInt();
		int firstNum = 0;
		int secondNum = 1;
		int next;

		for (int i = 0; i < n; i++) {
			System.out.println("" + firstNum);
			next = firstNum + secondNum;
			 firstNum = secondNum;
			 secondNum = next ;
			
		}
		sc.close();
	}

}
