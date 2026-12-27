package com.javaintro;

import java.util.Scanner;

// Reverse the order of words in a sentence without reversing individual words.
public class Testcase_string {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE STRING ");
		String str = sc.nextLine();
	int i ; 
		String[] words= str.split(" ");
		String result = " " ;
		
		for (i= words.length - 1 ; i>=0 ; i --) {
			result = result +words[i] + " " ; 
		}
		System.out.println("obtained result is "+ result.trim());
		sc.close();
	}

}
