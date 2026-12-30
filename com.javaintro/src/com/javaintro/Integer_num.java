package com.javaintro;

import java.util.Scanner;

// Given an integer n (e.g., n = 5), print its 
//multiplication table up to 10 (e.g., 5 x 1 = 5).
public class Integer_num {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter integer");
		int n = sc.nextInt();
		int num ; 
		
		for (int i=1 ; i<n ; i++) {
			num= n*i  ;
			System.out.println(""+num);
			
		}
			

	}

}
