package com.java.StudentData;

public class StudentDetails {
	int studentId;
	String name;
	int age;
	double marks1,marks2,marks3;
	
      StudentDetails(int studentId, String name, int age,double marks1,double marks2,double marks3) {
		this.studentId=studentId;
		this.name=name;
		this.age=age;
		this.marks1=marks1;
		this.marks1=marks2;
		this.marks1=marks3;
	}
	double calculateAverage() {
		return(marks1+marks2+marks3)/3 ;
		
	}
	void displayDetails() {
		System.out.println("Student ID: " + studentId);
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Marks: "+marks1+ ","+marks2+","+marks3);
		System.out.println("Average: %.2f\n "+calculateAverage());
		System.out.println("-------------------------");
		
	}

}
