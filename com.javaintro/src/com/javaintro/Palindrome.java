
package com.javaintro;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a word or a sentence ");
		String str = sc.nextLine();
		String reversestr = "" ; 
		int i ;
		char ch ; 
		
		for (i=0 ; i <(str.length()) ; i++) {
			ch = str.charAt(i);
			reversestr= ch + reversestr ; 
			
		}
		System.out.println("reverse of the string is "+reversestr);
		
		if (str.equals(reversestr)) {
			System.out.println(" GIVEN WORD IS A PALINDROME");
		}
		else {
			System.out.println("GIVEN WORD IS NOT A PALINDROME"); 
		}

	}

}
