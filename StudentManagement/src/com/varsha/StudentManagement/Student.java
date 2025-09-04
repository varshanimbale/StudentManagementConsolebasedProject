package com.varsha.StudentManagement;

public class Student
{
	int rollno;
    String name;
    double marks;
	public Student(int rollno, String name, double marks) 
	{
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
	}
	@Override
	public String toString()
	{
		return "\n-------------------------------------\nStudent Details\n\n"
				+ " rollno=" + rollno + ",\n name=" + name + ",\n marks=" + marks 
				+"\n\n--------------------------------------------\n";
	}
	
    
}
