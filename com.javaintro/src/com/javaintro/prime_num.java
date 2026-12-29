package com.javaintro;

//Write a Java program to check whether a given number is a prime number or not
import java.util.Scanner;

public class prime_num {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("");
		int num = sc.nextInt();

		boolean isPrime = true;
		if (num <= 1) {
			isPrime = false;
		} else {
			for (int i = 2; i < num; i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}
		
		if(isPrime == true) {
			System.out.println("PRIME");
		}
		else {
			System.out.println("NOT PRIME");
		}
		

		sc.close();
	}

}
