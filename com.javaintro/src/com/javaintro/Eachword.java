package com.javaintro;

import java.util.Scanner;
// reverse each word in the sentence without changing  word order 
public class Eachword {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER THE SENTENCE - ");
		String str = sc.nextLine();
		int i ;
		
		String word = "" ;
		String result = "" ; 
		
		for (i=0 ; i<(str.length()) ; i++)  {
			char ch = str.charAt(i); 
			
			if(ch != ' ' ) {
				word = ch + word ;
			}
			else {
				result = result + word +" " ; 
				word = "" ; 
			}
		
		}
		
		result = result + word ; 
		System.out.println("REVERSED SENTENCE IS "+result);
		sc.close();
		}



		

	}


