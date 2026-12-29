package com.javaintro;
//Write a Java program to identify and print duplicate elements in an array.
public class dup_element {

	public static void main(String[] args) {
	int	arr[] = {2,3,7,8,7,8,2,0,7,3,77,55,66,77,55,66,100} ; 
	for (int i =0 ; i<arr.length ; i++) {
		for (int j= i+1 ; j<arr.length ; j++) {
			if (arr[i] == arr[j]) {
				System.out.println("duplicate element is "+arr[i]);
				break ; 
			}
		
		}
	}

	}

}
