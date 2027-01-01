package com.javaintro;

import java.util.Scanner;

// Write a Java program to print sum of all nums from 0 to 100
public class Evenodd_n {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter n value ");
		int n = sc.nextInt();
		int sum=0;
		
		for (int i =0 ; i<=n ; i++) {
			sum = sum+i;
		}
		System.out.println(""+sum);

	}

}
