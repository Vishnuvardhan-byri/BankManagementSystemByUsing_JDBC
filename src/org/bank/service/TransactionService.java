package org.bank.service;

import java.util.ArrayList;

import org.bank.dao.TransactionDAO;
import org.bank.dto.TransactionDetails;

public class TransactionService {
	
	
	TransactionDAO transactionDAO = new TransactionDAO();
	
	public void addTransactionDetails(TransactionDetails transactionDetails)
	{
		boolean status = transactionDAO.insertingTransactionDetailsIntoDatabase(transactionDetails);
		if(status)
		{
			System.out.println("Transaction Details are Inserted Successfully Into Database...");
		}
		else
			System.out.println("Server error 500....!!!!");
	}
	
	public ArrayList<TransactionDetails> gettingTransactionStatement(long accountNumber)
	{
		return transactionDAO.gettingCustomerStatementByAccountNumber(accountNumber);
	}

}
