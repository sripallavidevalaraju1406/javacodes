package com.javaintro;
// An array contains numbers from 1 to N, but one number is missing. Find that missing number.
public class missing_num {
public static void main(String[] args) {
	
	int arr[] = {1,2,4,5};
	int n = arr.length + 1 ; 
	int total_sum = n*(n+1)/2 ;
	int actual_sum = 0 ; 
	for (int i=0 ; i<arr.length ; i++) {
		actual_sum = actual_sum + arr[i] ;
	}
	
	int missing_num = total_sum - actual_sum ; 
   System.out.println("missing num from the array - "+missing_num);
		
		
	}
	
}

