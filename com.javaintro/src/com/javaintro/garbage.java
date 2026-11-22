package com.javaintro;

public class garbage {
 @override
	protected void finalize() throws throwable   {
		System.out.println("finalize method called "); 
		
	}
  void hi() {
	  
	  System.out.println("good m guys");
	  System.out.println("good m guys ");
	  
	  System.out.println("helo guyzz ");
  }
  
  public static void main(String args[]) {
	  System.out.println("main method started ");
	  garbage e = new garbage() ; 
	  garbage e1 = new garbage();
	  garbage e2 = new garbage() ; 
	  garbage e3 = new garbage();
	  e.hi() ; 
	  
	  System.out.println(e1);
	  System.out.println(e2);
	  System.out.println(e3);

	  
	  System.out.println("main method ended ");

  }

}
