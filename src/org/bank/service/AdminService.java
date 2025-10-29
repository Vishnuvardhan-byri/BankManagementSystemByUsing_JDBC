package org.bank.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.bank.dao.AdminDAO;
import org.bank.dao.CustomerDAO;
import org.bank.dto.CustomerDetails;

public class AdminService {
	
	Scanner sc = new Scanner(System.in);
	AdminDAO adminDAO = new AdminDAO();
	CustomerService customerService = new CustomerService();
	CustomerDAO customerDAO = new CustomerDAO();
	
	public void adminLogin() 
	{
		System.out.println("Enter Admin EmailID");
		String aemailId = sc.next();
		System.out.println("Enter Admin Password");
		String apassword = sc.next();
		
		boolean status = adminDAO.selectAdminDetailsByUsingMailIdAndPassword(aemailId, apassword);
		if(status)
		{
			System.out.println("Login Successfull..!!!");
			System.out.println("Enter \n1.To Get all Customer Details "
					               + "\n2.To Accept Pending Details"
					              + " \n3.To Get All Closing Requests");
			switch (sc.nextInt()) {
			case 1: 
				System.out.println("Get all Customer Details");
				customerService.getAllCustomerDetailsToAdmin();
				break;
			case 2: 
				System.out.println("Accept Pending Details");
				providingPinAccNumForStatusPending();
				break;
			case 3: 
				System.out.println("Get All Closing Requests");
				break;

			default:
				System.out.println("Invalid Request..!!!");
				break;
			}
		}
		else
		{
			System.out.println("Invalid EmailId Or Password...");
		}
		
	}
	
	
	public List<CustomerDetails> allPendingDetails()
	{
		ArrayList<CustomerDetails> allPendingDetails  =customerService.getAllPendingDetails();
		
		for(CustomerDetails customerDetails : allPendingDetails)
		{
			System.out.println("Customer Name :"+customerDetails.getCustomerName());
			System.out.println("Customer MailId :"+customerDetails.getCustomerEmailId());
			
			long mobileNumber = customerDetails.getMobileNumber();
			String mobNumber = ""+mobileNumber;
			String finalMobileNumber = mobNumber.substring(0,3)+"****"+mobNumber.substring(6,9);
			
			System.out.println("Customer Mobile Number :"+finalMobileNumber);
			System.out.println("Customer gender :"+customerDetails.getCustomerGender());
			System.out.println("Customer Address :"+customerDetails.getCustomerAddress());
			System.out.println("Customer Amount :"+customerDetails.getCustomerAmount());
			System.out.println("--------------------------------------------------------------------");
			
		}
		System.out.println("Enter Customer EmailId");
		String customerMailId = sc.next();
		
		List<CustomerDetails> list =
		allPendingDetails.stream().filter((customer)->
		customer.getCustomerEmailId().equals(customerMailId)).collect(Collectors.toList());
		return list;
	}
	
	public void providingPinAccNumForStatusPending()
	{
		List<CustomerDetails> cDetails = allPendingDetails();
		CustomerDetails customerDetails = cDetails.get(0);
		
		
		Random random = new Random();
		int accountNumber = random.nextInt(10000000);
		if(accountNumber < 1000000)
		{
			accountNumber = accountNumber + 1000000;
		}
		int pinNumber = random.nextInt(10000);
		if(pinNumber < 1000)
		{
			pinNumber = pinNumber + 1000;
		}
		customerDetails.setAccountNumber(accountNumber);
		customerDetails.setPinNumber(pinNumber);
		customerDetails.setIfscCode("M16BANK007");
		customerDetails.setStatus("Active");
		System.out.println(customerDetails);
		customerService.updatingCustomerDetailsWhoseStatusIsPending(customerDetails);
	}
	
	
	


}
