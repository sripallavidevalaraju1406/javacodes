package com.javaintro;

import java.util.Scanner;

// Given a positive integer n (e.g., n = 28), check whether it is a Perfect Number or not. 
//A number is perfect if the sum of its proper divisors is equal to the number itself.
public class Perfect_num2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of n ");
		int num = sc.nextInt();
		
		
		int factnumber = fact(n);
		System.out.println("factorial of the number is - "+factnumber );
		
		 static int fact(int n) {
			 int f = 1 ;
			 
			 for(i=0 ; i <=n ; i++) {
				 f = f*i ;
			 }
				return f ;  
			 
			
		}
	}
	
	

}
