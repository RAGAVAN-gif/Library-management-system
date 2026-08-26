package com.mce.library;

import java.util.Scanner;

public class Driver {
	
	static void welcome() {
		Scanner sc = new Scanner(System.in);
		System.out.println("WELCOME TO LIBRARY");
		String authentication=null;
		
		
		
		while(true) {
//			
			System.out.println("1. SIGN IN.");
			System.out.println("2. SIGN UP. ");
			System.out.println("3. YOU WANTS TO EXIT.");
			int option=sc.nextInt();
			sc.nextLine();
			
			switch (option) {
			case 1:{
				System.out.print("ENTER USER NAME:");
				String name = sc.nextLine();
				
				System.out.print("ENTER PASSWORD:");
				String pass=sc.nextLine();
				authentication=Validation.validationUser(name ,pass);
				if("Allowed".equals(authentication)) {
					Driver.role(name, pass);
				}else {
					System.out.println("INVALID USER NAME AND PASSWORD.");
					System.out.println("PLEASE CREATE USER ACCOUNT.");
					CreateAccount.insertion();
				}
				break;
			}case 2:{
				System.out.println("CREATE USER ACCOUNT:");
				CreateAccount.insertion();
				break;
			}
			case 3:{
				System.out.println("THANK YOU!");
				return;
				
			}
			}
			if(authentication=="Allowed") {
				break;
			}else if(option==3) {
				break;
			}
		}
	}
	

	
	static void role(String name, String pass) {
		Scanner sc = new Scanner(System.in);
		while(true) {
			String value=null;
			System.out.println("WHICH IS YOUR ROLE: ");
			System.out.println("1. STUDENT.");
			System.out.println("2. LIBRARIAN.");
			System.out.println("3. WANT TO EXIT.");
			int option=sc.nextInt();
			switch (option) {
			case 1:{
				 String role="student";
				value = Validation.validUserRole(role, name, pass);
				
				if(role.equalsIgnoreCase(value)) {
					studentlist();
				}else {
					System.out.println("PLEASE CROSS CHECK YOUR ROLE");
				}
				break;
			}case 2:{
				String role="librarian";
				value = Validation.validUserRole(role, name, pass);
				
				if(role.equalsIgnoreCase(value)) {
					librarianlist();
				}else {
					System.out.println("PLEASE CROSS CHECK YOUR ROLE");
				}
				break;
			}
			case 3:{
				System.out.println("THANK YOU!");
				break;
			}
			}
			if(option==3) {
				break;
			}
			
		}
	}
	static void librarianlist() {


		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("1. SEARCH BOOK.");
			System.out.println("2. LIST BOOK.");
			System.out.println("3. ADD BOOK.");
			System.out.println("4. DELETE BOOK.");
			System.out.println("5. ISSUE BOOK.");
			System.out.println("6. VIEW REQUEST");
			System.out.println("7. YOU WANT TO EXIT.");
			int option = sc.nextInt();
			switch(option) {
			case 1:{
				LibrarianFunction.searchBook();
				break;
			}
			case 2:{
				LibrarianFunction.listOfBook();
				break;
			}
			case 3:{
				LibrarianFunction.addBook();
				break;
			}
			case 4:{
				LibrarianFunction.deleteBook();
				break;
			}
			case 5:{
				LibrarianFunction.issueBook();
				break;
			}
			case 6:{
				LibrarianFunction.seeRequest();
				break;
			}case 7:{
				System.out.println("Thank You!");
			}
			}
			if(option==7) {
				break;
			}
		}
	}
	
	static void studentlist() {



		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("1. SEARCH BOOK.");
			System.out.println("2. LIST BOOK.");
			System.out.println("3. REQUEST BOOK.");
			System.out.println("4. RETURN BOOK.");
			System.out.println("5. YOU WANT TO EXIT.");
			int option = sc.nextInt();
			switch(option) {
			case 1:{
				LibrarianFunction.searchBook();
				break;
			}
			case 2:{
				LibrarianFunction.listOfBook();
				break;
			}
			case 3:{
				StudentsFunction.requestBook();
				break;
			}
			case 4:{
				StudentsFunction.returnBook();
				break;
			}
			case 5:{
				System.out.println("Thank You!");
				break;
			}
			}
			if(option==5) {
				break;
			}
		}
	}
	

	public static void main(String[] args) {
		Driver.welcome();
		

 }
}
