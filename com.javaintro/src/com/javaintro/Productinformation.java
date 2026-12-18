package com.javaintro;
//Create a Product class with productName and price
//. Inside the parameterized constructor and print the data by using display() method
public class Productinformation { String keybord ;
	String productname=  keybord ;
	int price = 98 ; 

	public static void main(String[] args) {
  Productinformation p = new Productinformation( "laptop" , 500 ); 
  
  p.display();
		
	}
	void display() {
		System.out.println("product name is "+productname);
		System.out.println("price of the product "+price );
	}
	
	Productinformation( String productname ,int  price ){
		
		this.productname = productname;
		this.price = price;
		
	}
	

}
