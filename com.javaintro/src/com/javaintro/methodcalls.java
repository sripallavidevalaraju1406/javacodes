package com.javaintro;

public class methodcalls {

	void instancemethod() {
		System.out.println("instance method executed " );
	}
	
	public static void main(String[] args) {
		
		staticmethod() ; 

	}
		static void staticmethod ()
		{	
		System.out.println("static method opened  "); 

		
		methodcalls obj = new methodcalls(); 
		obj.instancemethod();
		
		
		
			System.out.println("static method eclosed  "); 
		}
	}

