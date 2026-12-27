package com.javaintro;

import java.util.Scanner;

// Check whether two strings are reverse of each other.
public class Reverse_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE 1ST STRING ");
		String str = sc.nextLine();
		System.out.println("ENTER THE 2nd STRING ");
		String reversestr = sc.nextLine();
		
		
		int i ;
		String result = "";
		
		
		for (i=0 ; i<(str.length());i++){
			char ch = str.charAt(i);
			
			result = ch + result  ; 
			
			
		}
		
		
		 
		System.out.println("reverse of String -"+result);
	
		if (result.equals(reversestr)) {
			System.out.println(" two strings are reverse of each other ");
		}
		else {
			System.out.println("strings are not reverse of each other ");
		}
		
		
		sc.close();
		
		
		
	}

}
