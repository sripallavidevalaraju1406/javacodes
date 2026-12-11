package com.javaintro;
import java.util.Scanner ; 

public class languagefundamentals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("main method started  ");
		Scanner sc = new Scanner(System.in);
		
		
		
		
		
		System.out.println("enter ur first name ");
		String firstname = sc.nextLine();
		
		System.out.println("entr ur last name ");
		String lastname = sc.next();
		
		System.out.println("enter your age ");
		int age = sc.nextInt();
		
		System.out.println("enter ur height");
		double height = sc.nextDouble();
		System.out.println("enter your weight");
		float weight = sc.nextFloat();
		System.out.println("enter your address");
		String address = sc.nextLine();
		sc.nextLine();
		System.out.println("enter your gender");
		String gender = sc.nextLine();
		
		System.out.println("main method ended");
	}

}
