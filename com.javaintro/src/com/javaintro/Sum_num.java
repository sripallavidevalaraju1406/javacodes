package com.javaintro;

import java.util.Scanner;

// print even numbers from 0 to 100 
public class Sum_num {

	public static void main(String[] args) {
		 
		Scanner sc= new Scanner(System.in);
		System.out.println("enter range ");
		int n = sc.nextInt();
		 
		
		for (int i=0 ; i<n ; i++) {
			if(i%2 == 0 ) {
				System.out.println(i);}
				
			
		}

	}

}
