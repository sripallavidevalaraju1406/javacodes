package com.javaintro;

import java.util.Scanner;

// factorial of a num
public class Factorial_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int factorial =1 ;
		for(int i=1 ; i<=num ; i++){
			factorial = i*factorial ; 
		}
		System.out.println(""+factorial);

	}

}
