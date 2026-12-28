package com.javaintro;

public class distinct_arrays {

	public static void main(String[] args) {
	
		int arr[]= {2,34,33,22,11,4,3} ; 
		
		int max = java.lang.Integer.MIN_VALUE;
		
		int secondmax = java.lang.Integer.MIN_VALUE ;
		int i ;
		for (i=0 ; i<arr.length ; i++) {
			if (arr[i] > max) { 
			max=  arr[i];
			   }
			else if (arr[i] != max && arr[i]>secondmax){
				
				 secondmax= arr[i] ; 
				
			}
		}
		System.out.println("first max element is "+max);
		System.out.println("second max - "+secondmax);
	}

}
