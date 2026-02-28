package com;
import model.Student;

import java.sql.SQLException;
import java.util.Scanner;

import customexception.InvalidStudentException;
import dao.StudentDAO;
public class App extends customexception.InvalidStudentException {
	
	static void addStudent() throws InvalidStudentException {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Student Name [Name should not be Empty or contain any Numbers]:\n");
		String nm=sc.next();
		InvalidStudentException ise = new InvalidStudentException();
		try {
			ise.isValidName(nm);
			System.out.println("Enter Student email [Must contain '@' symbol]:\n");
			String eml=sc.next();
			ise.isValidEmail(eml);
			System.out.println("Enter Student age [Must be a positive Number]:\n");
			int age=sc.nextInt();
			ise.isValidAge(age);
			System.out.println("Enter Student Mobile-No. [Must have 10digits]:\n");
			long mb=sc.nextLong();
			ise.isValidMob(mb);
			Student s= new Student(nm,eml,age,mb);
			StudentDAO sd=new StudentDAO();
			sd.insertStudent(s.getNm(), s.getEml(), s.getAge(), s.getMb());
			
		} catch (InvalidStudentException e) {
			System.out.println("One or more Details not Valid !! Try again..");
			displaymenu();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			displaymenu();
		}
	}
	
	static void viewStudent() {
		StudentDAO sd=new StudentDAO();
		try {
			sd.viewAllStudents();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("DATABASE Error !!");
		}
	}
	
	static void updateStudent() {
		Scanner sc=new Scanner(System.in);
		StudentDAO sd=new StudentDAO();
		InvalidStudentException ise = new InvalidStudentException();
		try {
			System.out.println("Enter Student Mobile-No. [Must have 10digits]:\n");
			long mb=sc.nextLong();
			ise.isValidMob(mb); 
			System.out.println("Enter new Student email [Must contain '@' symbol]:\n");
			String eml=sc.next();
			ise.isValidEmail(eml);
			sd.updateStudentByMobNo(mb,eml);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("DATABASE Error !!");
			e.printStackTrace();
		} catch (InvalidStudentException e) {
			// TODO Auto-generated catch block
			System.out.println("Please try with correct mobile no. & correct email !!");
		} finally {
			displaymenu();
		}
	}
	
	static void deleteStudent() {
		Scanner sc=new Scanner(System.in);
		StudentDAO sd=new StudentDAO();
		InvalidStudentException ise = new InvalidStudentException();
		try {
			System.out.println("Enter Student ID:\n");
			int id=sc.nextInt();
			sd.deleteStudentByID(id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("DATABASE Error !!");
		} finally {
			displaymenu();
		}
	}
	
    static void displaymenu(){
    	int p=0;
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Press 1 to Display Menu or 0 to Exit !!");
    	p=sc.nextInt();
        	if(p==0) {
        		System.out.println("Thank For Using Our Console !! Have a good day !!");
        		return;
        	}
    		System.out.println("Student Management Console Menu");
	    	System.out.println("Options:-");
	    	System.out.println("1. Add a Student");
	    	System.out.println("2. View all Student");
	    	System.out.println("3. Update Student-email by Mobile No.");
	    	System.out.println("3. Delete Student by ID");
	    	System.out.println("\nEnter Your Choice: (1/2/3/4): ");
	    	int ch=sc.nextInt();
	    	switch(ch) {
	    		case 1:
					try {
						addStudent();
					} catch (InvalidStudentException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	    			displaymenu();
	    			break;
	    		case 2:
	    			viewStudent();
	    			displaymenu();
	    			break;
	    		case 3:
	    			updateStudent();
	    			displaymenu();
	    			break;
	    		case 4:
	    			deleteStudent();
	    			displaymenu();
	    			break;
	    		default:
	    			System.out.println("Enter Valid choice !!");
	    			
	    			break;
	    	}
    }
	
	public static void main( String[] args )
    {
		
        System.out.println("Welcome To Student Management Console !!");
        displaymenu();
        
    }
}
