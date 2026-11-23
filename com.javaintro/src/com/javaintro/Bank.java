package com.javaintro;

public class Bank {

	void setdetails() {
		// TODO Auto-generated method stub
		int userno1 = 1 ;
		int accountnumber1 = 3455 ; 
		String holdername1 = "pallavi" ; 
		long mobilenumber1 = 3498209934L ; 
		int IFSCCODE1 = 342; 
		int balance1 = 12000 ; 
		
		
		int userno2 = 2 ;
		int accountnumber2 = 3422 ; 
		String holdername2 = "Harshini" ; 
		long mobilenumber2 = 4432945509L ; 
		int IFSCCODE2 = 999 ; 
		int balance2 = 4444; 
		
		System.out.println(holdername1   + balance1+ "AUTO INCREMENT OF ACCOUNT NO : " +  ++accountnumber1);
		System.out.println(holdername2  + balance2 + "AUTO INCREMENT OF ACCOUNT NO : " + ++accountnumber2 ) ;
	}
	
		
	public static void main(String[] args)
	{	
		 Bank b = new Bank() ;
		 b.setdetails() ; 

	}

}
