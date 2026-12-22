package com.javaintro;

import java.util.Scanner;

// 2. Student Grading System: Take marks (0–100) as input and assign a grade:
//• 90–100: Grade A
// 80–89: Grade B
// 70–79: Grade C
// 60–69: Grade D
// Below 60: Fail
// Also handle invalid input
  // (less than 0 or greater than 100).
public class Grading_marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("MAIN METHOD STARTED ");
Scanner sc = new Scanner(System.in);
System.out.println("enter your marks  ");
double marks = sc.nextDouble();
if(marks>0 & marks < 60) {
	System.out.println(" FAILED ");
}
else if (marks>=60 & marks<=69) {
	System.out.println("GRADE D ");
}
else if (marks >= 70 & marks <= 79) {
	System.out.println("GRADE C ");
}
else if (marks >= 80 & marks <=89) {
	System.out.println("GRADE B  ");
}
else if (marks >= 90 & marks <= 100) {
	System.out.println("GRADE A  ");
	
}
else if(marks <= 0 && marks>=100){
	System.err.println("INVALID INPUT");
}

else {
	System.err.println("INVALID");
}
















	}

}
