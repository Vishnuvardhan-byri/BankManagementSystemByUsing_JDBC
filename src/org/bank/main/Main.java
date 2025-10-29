package org.bank.main;

import java.util.Scanner;         
                                       
import org.bank.service.AdminService;
import org.bank.service.CustomerService;

public class Main {
	
	public static void main(String[] args) {
		CustomerService customerService = new CustomerService();
		AdminService adminService = new AdminService();
		
		System.out.println("********-------- Welcome To M16_Bank ********-----------");
		System.out.println("Enter 1 for Customer Login\nEnter 2 for Customer Registration"
				+ "\nEnter 3 for Admin Login");
		
		Scanner sc = new Scanner(System.in);
		int userChoice = sc.nextInt();
		switch(userChoice)
		{
		case 1:
			System.out.println("Customer Login");
			customerService.customerLogin();
			break;
		case 2:
			System.out.println("Customer Registration");
			customerService.customerRegistration();
			break;
		case 3:
			System.out.println("Admin Login");
			adminService.adminLogin();
			break;
		default:
			System.out.println("Invalid Request");
			break;
		}
	}

}
