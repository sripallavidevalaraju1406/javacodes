package com.javaintro;

import java.util.Scanner;

//1. Calculate the total electricity bill based on units consumed:
//• First 50 units: ₹0.50/unit
//• Next 100 units (51–150): ₹0.75/unit
//• Next 100 units (151–250): ₹1.20/unit
//• Above 250 units: ₹1.50/unit

public class Electricitybill {

	public static void main(String[] args) {

		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter units consumed");
	double units = sc.nextDouble() ;
	
	if (units<= 50) {
		System.out.println("total electricity bill is "+ units*0.50);

	}
	
	else if (units >=51 && units <=150 ) {
		System.out.println("total electricity bill is "+ units*0.75);
	}
	else if (units>=151 && units <= 250) {
		System.out.println("total electricity bill is "+ units*1.20);

	}
	else if (units>= 250) {
		System.out.println("total electricity bill is "+ units*1.50);
	}
		else {
			System.err.println("INVALID VALUE");

		}

	
	
		}

}
