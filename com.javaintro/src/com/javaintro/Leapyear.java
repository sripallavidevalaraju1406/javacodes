package com.javaintro;

import java.util.Scanner;

// Check if a given year is a leap year using nested conditions:
//• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.
public class Leapyear {

	public static void main(String[] args) {
System.out.println("MAIN METHOD STARTED ");
Scanner sc = new Scanner(System.in);
System.out.println(" ETNER YEAR -  ");
int year= sc.nextInt();
 
	 
	 	
 if (year % 4 ==0 ) {
if(year %100 ==0 )  {
	if(year %400 ==0){
	 System.out.println("the given year is a leap year ");  }
	
	 else {
		 System.out.println("the given year is not a leap year ");
	 }
}
	
	else {
		 System.out.println("GIVEN YEAR IS LEAP YEAR");} }
		 else{
			 System.out.println("the given year is not a leap year ");

		 }
	 }
 

}


