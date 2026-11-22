package com.javaintro;

public class garbagepractice {
@override
protected void finalize() throws throwable  {
	System.out.println(" Finalize class called ");
}

void hello() {
	System.out.println(" hello guys ");
	System.out.println(" hello2 ");
	System.out.println(" hello 4  ");

}


	public static void main(String[] args) {
		
		System.out.println(" main method  class called ");

		
		garbagepractice g = new garbagepractice();
		
		garbagepractice g1= new garbagepractice();
		garbagepractice g2 = new garbagepractice();
		garbagepractice g3 = new garbagepractice();
		
		
		

		// NULLYFYING THE OBJECT 
		g1 = null ;
		// REASSIGNING THE OBJECT 
		g3 = g2 ; 
		// ANONYMOUS OBJECT 
		 new garbagepractice().hello();
		 
		 
		 System.gc(); 
		 
		 System.out.println(g1);
		 System.out.println(g2);
		 System.out.println(g3);
		 
		 
		System.out.println(" main method ended  ");

		// TODO Auto-generated method stub

	}

}
