package com.javaintro;



import java.util.Scanner;

public class StudentDetails {

    // No Return Type + With Parameters
    void displayStudentDetails(int id, String name, int age) {

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        sc.nextLine(); // Consume the newline

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Student Age:");
        int age = sc.nextInt();

        StudentDetails s = new StudentDetails();

        // Calling the method by passing arguments
        s.displayStudentDetails(id, name, age);

        sc.close();
    }
}
