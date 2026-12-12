package com.javaintro;


public class carcode {
	
	String brand ; 
	String model ; 
	int year ; 
	
	
	carcode(String brand , String model , int year ){
		
		this.brand= brand ; 
		this.model = model ; 
		this.year = year ; 
		}
	
	  carcode(String brand, String model) {
	        this(brand, model, 2026);
	    }
	  


	public static void main(String[] args) {
		
		 carcode c1 = new carcode ("toyota", "fortuner");
		 
		 System.out.println("car brand :"+c1.brand);
		 System.out.println("car model :"+c1.model);
		 System.out.println("year :"+c1.year); 
		
		

	}

}
