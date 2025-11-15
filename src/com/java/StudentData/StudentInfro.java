package com.java.StudentData;

import java.util.Scanner;

public class StudentInfro {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.err.println("====Enter Student details=====");
		StudentDetails[] stud =new StudentDetails[3];
		for (int i = 0; i < 3; i++) {
			System.out.println("\nEnter details for students "+(i+1)+" : ");
			System.out.print("Student ID:");
			 int id = sc.nextInt();
			 sc.nextLine();
			 
			 System.out.print("Name:");
			  String name = sc.nextLine();
			  System.out.println("Age:");
			  int age = sc.nextInt();
			  System.out.print("Marks 1:");
			  Double m1 = sc.nextDouble();
			  System.out.print("Marks 2:");
			  Double m2 = sc.nextDouble();
			  System.out.print("Marks 3:");
			  Double m3 = sc.nextDouble();
			  
			  stud[i] = new StudentDetails(id,name,age,m1,m2,m3); 
		}
		System.out.println("\n======= Students Details =========== ");
		for (StudentDetails s : stud) {
			s.displayDetails();
			
		}
		sc.close();

	}

}
