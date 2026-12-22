package com.javaintro;

import java.util.Scanner;

public class Vote_eligibility {
// Take a person's age as input. Print if they are eligible to vote (18+).
	//If they are 60 or older, also print that they qualify for senior citizen benefits.
	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("main method started ");
Scanner sc = new Scanner(System.in);
System.out.println("enter your age ");
 
int age = sc.nextInt();
if(age>=18) {
	System.out.println("YOU ARE ELIGIBLE TO VOTE  ");

}
else if (age>=60) {
	System.out.println("you are eligbile for voting and You are eligible for senior cetizen benifits ");

}else {
System.out.println("You are not eligible ");}


	}

}
