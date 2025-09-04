package com.varsha.StudentManagement;

import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {
        Student[] s = new Student[50];
        int c = 0;
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\t===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: {
                    if (c < s.length) {
                        System.out.print("Enter Roll No: ");
                        int roll = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();
                        sc.nextLine();

                        s[c] = new Student(roll, name, marks);
                        c++;
                        System.out.println("Student Added Successfully....");
                    } else {
                        System.err.println("Admission is full, Student Cannot be Added ");
                    }
                }
                break;

                case 2: {
                    if (c == 0) {
                        System.out.println("No Student Added");
                    } else {
                    	System.out.println("----------------------");
                        System.out.println("Students List : ");
                        for (int i = 0; i < c; i++) {
                            System.out.println(s[i]);
                        }
                    }
                }
                break;

                case 3: {
                    System.out.print("Enter a roll no for Searching: ");
                    int search = sc.nextInt();
                    boolean f = false;
                    for (int i = 0; i < c; i++) {
                        if (s[i].rollno == search) {
                            System.out.println("Student is found: " + s[i]);
                            f = true;
                            break;
                        }
                    }
                    if (!f) {
                        System.out.println("Not Found");
                    }
                }
                break;

                case 4: {
                    System.out.print("Enter roll no for updating: ");
                    int uroll = sc.nextInt();
                    sc.nextLine();
                    boolean u = false;
                    for (int i = 0; i < c; i++) {
                        if (s[i].rollno == uroll) {
                            System.out.print("Enter New Name: ");
                            String upName = sc.nextLine();
                            System.out.print("Enter New Marks: ");
                            double upMarks = sc.nextDouble();
                            sc.nextLine();

                            s[i].name = upName;
                            s[i].marks = upMarks;
                            System.out.println("Student Updated Successfully...");
                            u = true;
                            break;
                        }
                    }
                    if (!u) {
                        System.out.println("Student not Found");
                    }
                }
                break;

                case 5: {
                    System.out.print("Enter Roll No to Delete: ");
                    int delRoll = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;
                    for (int i = 0; i < c; i++) {
                        if (s[i].rollno == delRoll) {
                            s[i] = s[c - 1];
                            s[c - 1] = null;
                            c--;
                            System.out.println("Student Deleted Successfully...");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found");
                    }
                }
                break;

                case 6: {
                    System.out.println("Thank you!..... ");
                    System.out.println("Visit Again!!!!");
                    sc.close();
                    System.exit(0);
                }
                break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
