package org.bank.service;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.bank.dao.CustomerDAO;
import org.bank.dto.CustomerDetails;
import org.bank.dto.TransactionDetails;
import org.bank.exception.CustomerInvalidDataException;
public class CustomerService {
	
	Scanner sc = new Scanner(System.in);
	CustomerDetails customerDetails = new CustomerDetails();
	CustomerDAO customerDAO = new CustomerDAO();
	TransactionService transactionService = new TransactionService();
	
	ArrayList<CustomerDetails> allCustomerDetails = customerDAO.getAllCustomerDetails();
	
	public ArrayList<CustomerDetails> getAllPendingDetails()
	{
		return customerDAO.selectAllCustomerDetailsByUsingStatus();
	}

   // From Here To
	public void validatingCustomerMobileNumber()
	{
		while(true)
		{
			try
			{
				long mobileNumber = sc.nextLong();
				if(mobileNumber > 6000000000l && mobileNumber < 9999999999l)
				{
					long mobileCount = allCustomerDetails.stream().filter((customer)-> customer.getMobileNumber()==mobileNumber).count();
					if(mobileCount>0)
						throw new CustomerInvalidDataException("Already- Mobile Number Existed...");
					else
					{
						customerDetails.setMobileNumber(mobileNumber);
						break;
					}
					
				}
				else
				{
					System.out.println("Invalid Mobile Number \nRe-Enter Valid Mobile Number");
				}
			}
			catch(CustomerInvalidDataException e)
			{
				System.out.println(e.getExceptionMessage());
				System.out.println("Re-Enter Valid Mobile Number");
			}
		}
	}
	public void validatingCustomerAadharNumber()
	{
		while(true)
		{
			try
			{
				long aadharNumber = sc.nextLong();
				if(aadharNumber > 100000000000l && aadharNumber < 999999999999l)
				{
					long aadharCount = allCustomerDetails.stream().filter((customer)-> customer.getAadharNumber()==aadharNumber).count();
					if(aadharCount > 0)
					{
						throw new CustomerInvalidDataException("Already AadharNumber Existed..");
					}
					else
					{
						customerDetails.setAadharNumber(aadharNumber);
						break;
					}		
				}
				else
					System.out.println("Invalid AadharNumber \nRe-Enter valid AadharNumber");
			}
			catch(CustomerInvalidDataException e)
			{
				System.out.println(e.getExceptionMessage());
				System.out.println("Re-Enter valid AadharNumber");
			}
		}
	}
	public boolean validatingCustomerName(String name)
	{
		for(int i=0;i<=name.length()-1;i++)
		{
			char ch = name.charAt(i);
			if(!(ch>='a' && ch<='z') && !(ch>='A' && ch<='Z'))
			{
				return false;
			}
		}
		return true;
	}
	public void validatingCustomerEmailId()
	{
		while(true)
		{
		  try {
				String email = sc.next();
				if(email.endsWith("@gmail.com"))
				{
					long emailCount = allCustomerDetails.stream().filter((customer)-> 
					customer.getCustomerEmailId().equals(email)).count();
					
					if(emailCount > 0)
						throw new CustomerInvalidDataException("Already EmailId Exisetd..");
					else
					{
						customerDetails.setCustomerEmailId(email);
					    break;
					}
				}
				else
					System.out.println("Invalid EmailId \nRe-Enter Valid EmailID");
			}
			catch(CustomerInvalidDataException e)
			{
				System.out.println(e.getExceptionMessage());
				System.out.println("Re-Enter Valid EmailId");
			}
		}
	}
	public boolean validatingCustomerPanNumber(String pan)
	{
		if(pan.length() == 10)
		{
			for(int i=0;i<=pan.length()-1;i++)
			{
				char ch = pan.charAt(i);
				if(i<=4 || i==pan.length()-1)
				{
					if(!(ch>='A' && ch<='Z'))
						return false;
				}
				else
				{
					if(!(ch>='0' && ch<='9'))
						return false;
				}
			}
			return true;
		}
		else
			return false;
	}
	public void validatingCustomerGender(String gender)
	{
		if(gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female") || gender.equalsIgnoreCase("others"))
		{
			customerDetails.setCustomerGender(gender);
		}
		else
			throw new CustomerInvalidDataException("Invalid Gender");
	}
	public boolean validatingCustomerDateOfBirth(String dob)
	{
		if(dob.length() <= 10 && dob.length() >=6)
		{
			for(int i=0;i<=dob.length()-1;i++)
			{
				char ch = dob.charAt(i);
				if(!(ch>='0' && ch<='9') || ch!='-' || ch!='/')
					return false;
			}
			return true;
		}
		else
			return false;
	}
	
	public void customerRegistration()
	{
		
		System.out.println("Enter Customer Name");
		String cName = sc.next();
		if(validatingCustomerName(cName))
		{
			customerDetails.setCustomerName(cName);
		}
		else
			throw new CustomerInvalidDataException("Invalid Customer Name");
		
		System.out.println("Enter Customer EmailId");
		validatingCustomerEmailId(); 
		
		System.out.println("Enter Customer Mobile Number");
		validatingCustomerMobileNumber();
		
		System.out.println("Enter Customer Aadhar Number");
		validatingCustomerAadharNumber();
		
		System.out.println("Enter Customer PAN Number");
		String cPanNumber = sc.next();
		long panNumberCount =allCustomerDetails.stream().filter((customer)-> customer.getPanNumber().equals(cPanNumber)).count();
		if(panNumberCount > 0)
			throw new CustomerInvalidDataException("Pan Number Already Existed...");
		
		if(validatingCustomerPanNumber(cPanNumber))
			customerDetails.setPanNumber(cPanNumber);
		else
			throw new CustomerInvalidDataException("Invalid Pan Number");
		
		System.out.println("Enter Customer Gender");
		String cGender = sc.next();
		validatingCustomerGender(cGender);
		
		System.out.println("Enter Customer DOB");
		String dob = sc.next();
		customerDetails.setDateOfBirth(Date.valueOf(dob));
		
		
		System.out.println("Enter Customer Address");
		String cAddress = sc.next();
		if(cAddress.length()>1)
		{
			customerDetails.setCustomerAddress(cAddress);
		}
		else
			throw new CustomerInvalidDataException("Invalid Address");
		
		System.out.println("Enter Customer Amount");
		double cAmount = sc.nextDouble();
		if(cAmount>0)
		{
			customerDetails.setCustomerAmount(cAmount);
		}
		else
			throw new CustomerInvalidDataException("Invaild Amount");
		
		//customerDetails.setDateOfBirth(Date.valueOf(dob));
		
		if(customerDAO.insertCustomerDetails(customerDetails))
		{
			System.out.println("Registration Successfull");
		}
		else
		{
			System.out.println("Server error 500");
		}
		
		// UpTo Here its all About Customer Registration and Customer Validation...
	}
	  
	public void getAllCustomerDetailsToAdmin()
	{
		customerDAO.displayAllCustomerDetailsToAdmin();
	}
	
	
	public void updatingCustomerDetailsWhoseStatusIsPending(CustomerDetails customerDetails) {
		
		if(customerDAO.updatingAccNumPinNumberIFSCAndStatus(customerDetails))
		{
			System.out.println("Data Updated Successfully...!!!");
		}
		else
		{
			System.out.println("Invalid EmailID...");
		}
	}
	
	
	public void customerLogin() {
		
		System.out.println("Enter EmailId or MobileNumber");
		String mailIdOrMobileNumber = sc.next();
		CustomerDetails customerDetails = customerDAO.customerLoginByUsingMailIDOrMobileNumber(mailIdOrMobileNumber);
		
		try
		{
			String customerStatus = customerDetails.getStatus();
			if(customerStatus.equalsIgnoreCase("Active"))
			{
				System.out.println("Enter customer PIN Number");
				int pinNumber = sc.nextInt();
				boolean status = customerDAO.selectCustomerDetailsByUsingPIN(mailIdOrMobileNumber,pinNumber);
				if(status)
				{
					System.out.println("Login Successfull....");
					long accNum = customerDetails.getAccountNumber();
					customerOperations(accNum);
				}
				else
					System.out.println("Invalid PIN...!!!");
			}
			else
			{
				System.out.println("Still Account is Pending....");
			}
		}
		catch (NullPointerException e) {
			
			System.out.println("Invalid Credentials...!!!!");
		}
	}
	
	
      public void customerOperations(long accNum) {
    	  
    	  while(true)
    	  {
    		  System.out.println("Enter Your Option \n1.For Withdrawl \n2.For Deposit \n3.For CheckBalance "
                        + "\n4.For CheckStatement \n5.For MobileTransaction "
                        + "\n6.For Changing PINnumber \n7.for Closing Account");

				int userChoice = sc.nextInt();
				
				switch(userChoice)  {
				case 1:
				System.out.println("Selected Withdrawl Operation");
				withdrawlOperation(accNum);
				break;
				case 2:
				System.out.println("Selected Deposit Operation");
				depositOperation(accNum);
				break;
				case 3:
				System.out.println("Selected CheckBalance");
				break;
				case 4:
				System.out.println("Selected CheckStatement");
				checkStatementOperation(accNum);
				break;
				case 5:
				System.out.println("Selected MobileTransaction");
				break;
				case 6:
				System.out.println("Selected For Changing PINnumber");
				changingPin(accNum);
				break;
				case 7:
				System.out.println("Selected For Closing Account");
				break;
				
				default: 
				System.out.println("Invalid Request..!!!");
				break;
				}
				
				System.out.println("Do You Want To Continue \nEnter");
				System.out.println("1. For YES \n2.For NO");
				int choice = sc.nextInt();
				if(choice==2)
				{
					System.out.println("Thank YOU.......");
					break;
				}
    	  }
      }
	
	  
	
      public void withdrawlOperation(long accNum) {   // Debit_Operation
    	  
    	  System.out.println("Enter Account Number");
    	  long accountNumber = sc.nextInt();
    	  CustomerDetails customerDetails = customerDAO.selectingCustomerDetailsByUsingAccountNumber(accountNumber);
    	  
    	  if(customerDetails != null && accNum == accountNumber)
    	  {
    		  System.out.println("Ente the Amount to withdraw");
    		  double withdrawAmount = sc.nextDouble();
    		  double cusomerTotalAmount = customerDetails.getCustomerAmount();
    		  
    		  if(withdrawAmount >0 && withdrawAmount <=cusomerTotalAmount)
    		  {
    			 double remBalanceAmount= cusomerTotalAmount - withdrawAmount;
    			 System.out.println("Remaining Balance : "+remBalanceAmount);
    			 
    		//  Update Of Balance Amount Into Database..
    			boolean balAmountStatus = customerDAO.updateBalanceAmountIntoTheDatabseByUsingAccNumber(remBalanceAmount, accountNumber);
    			if(balAmountStatus)
    			{
    				System.out.println("Amount withdrawn Successfully...");
    				TransactionDetails trDetails = new TransactionDetails();
    				trDetails.setTransactionType("Debit");
    				trDetails.setTransactionAmount(withdrawAmount);
    				trDetails.setTransactionDate(LocalDate.now());
    				trDetails.setTransactionTime(LocalTime.now());
    				trDetails.setAccountNumber(accountNumber);
    				trDetails.setBalanceAmount(cusomerTotalAmount);
    				trDetails.setrAccountNumber(accountNumber);
    				transactionService.addTransactionDetails(trDetails);
    			}
    			else
    				System.out.println("Under Process....!!!");
    		  }
    		  else
    		  {
    			 if(withdrawAmount <=0)
    				 System.out.println("Invalid Amount..!!!");
    			 else
    				 System.out.println("Insufficeient-Balance"); 
    		  }
    	  }
    	  else
    	  {
    		  System.out.println("Invalid Account Number");
    	  }

	}
      
      public void depositOperation(long accNumber)    // Credit Operation
      {
    	  System.out.println("Enter Account Number");
    	  long accountNumber = sc.nextLong();
    	  CustomerDetails customerDetails = customerDAO.selectingCustomerDetailsByUsingAccNumber(accountNumber);
    	  
    	  if(customerDetails !=null && accNumber == accountNumber)
    	  {
    		  double customerOriginalAmount = customerDetails.getCustomerAmount();
    		  
    		  System.out.println("Enter The Amount to Deposit");
    		  int amount = sc.nextInt();
    		  if(amount > 0)
    		  {
    			  customerOriginalAmount = customerOriginalAmount + amount;
    			  boolean depositStatus = customerDAO.updatingDepositAmountIntoTheDatabase(customerOriginalAmount, accountNumber);
    			  if(depositStatus)
    			  {
    				  System.out.println("Amount Deposited Succesfully....");
        			  System.out.println("Your Avaliable Balance is :"+customerOriginalAmount);
        			  
        			  TransactionDetails transactionDetails = new TransactionDetails();
        			  transactionDetails.setTransactionType("Credit");
        			  transactionDetails.setTransactionAmount(amount);
        			  transactionDetails.setTransactionDate(LocalDate.now());
        			  transactionDetails.setTransactionTime(LocalTime.now());
        			  transactionDetails.setAccountNumber(accountNumber);
        			  transactionDetails.setBalanceAmount(customerOriginalAmount);
        			  transactionDetails.setrAccountNumber(accountNumber);
        			  transactionService.addTransactionDetails(transactionDetails);
    			  }
    			  else
    				  System.out.println("Server Issue 501....!!!");
    		  }
    		  else
    			  System.out.println("Invalid Amount...!!!");
    	  }
    	  else
    	  {
    		  System.out.println("Invalid Account Number..!!!");
    	  }
      }
      
      
      
      public void checkStatementOperation(long accNum) {         // Transaction Statement
    	  
    	  System.out.println("Enter Account Number to Get the Statement");
    	  long accountNumber = sc.nextLong();
    	  
    	  if(accNum == accountNumber)
    	  {
    		  ArrayList<TransactionDetails> allTransactionDetails = transactionService.gettingTransactionStatement(accountNumber);
    		  
    		  for(TransactionDetails transactionDetails : allTransactionDetails)
    		  {
    			  System.out.println("Transaction Type is :"+transactionDetails.getTransactionType());
    			  System.out.println("Transaction Amount is "+transactionDetails.getTransactionAmount());
    			  
    			  System.out.println("Transaction Date :"+transactionDetails.getTransactionDate());
    			  System.out.println("Transaction Time :"+transactionDetails.getTransactionTime());
    			  
    			  System.out.println("Account Number :"+transactionDetails.getAccountNumber());
    			  System.out.println("Balance Amount :"+transactionDetails.getBalanceAmount());
    			  System.out.println("Receiver Account Number :"+transactionDetails.getrAccountNumber());
    			  System.out.println("*********-----------***********---------------");
    		  }
    		  
    		 /* List<TransactionDetails>allTD = allTransactionDetails.stream().collect(Collectors.toList());
    		  allTD.forEach(null);  */
  
    	  }
    	  else
    	  {
    		  System.out.println("Invalid Account Number..!!!");
    	  }
    	  
	}
      
      
      public void changingPin(long accNum)
      {         // For Changing PIN Number
    	  
    	  System.out.println("Enter Account Number To Change PIN");
    	  long accountNumber = sc.nextLong();
    	  
    	  if(accNum == accountNumber && customerDAO.toChangeCustomerPIN(accountNumber))
    	  {
		     System.out.println("Enter Your New PIN");
			 int newPIN = sc.nextInt();
			 System.out.println("Enter PIN to Confirm");
			 int confirmPIN = sc.nextInt();
			 if(newPIN == confirmPIN)
			 {
				 if(customerDAO.updatingCustomerPINByUsingAccountNumber(confirmPIN, accountNumber))
				 {
					 System.out.println("Your PIN Updated Successfully into Database...");
				 }
				 else
				 {
					 System.out.println("Server Issuee 500...!!");
				 }
			 }
			 else
				 System.out.println("InCorrect PIN..!!!!");
    	  }
    	  else
    	  {
    		  System.out.println("Invalid Account Number...!!!!");
    	  }
      }
      
      
      
      
      
      
      
      
	

}
