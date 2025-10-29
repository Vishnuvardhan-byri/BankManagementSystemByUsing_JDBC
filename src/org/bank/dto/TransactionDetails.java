package org.bank.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class TransactionDetails {
	
	private int transactionID;
	private String transactionType;
	private double transactionAmount;
	private LocalDate transactionDate;
	private LocalTime transactionTime;
	private long accountNumber;
	private double balanceAmount;
	private long rAccountNumber;
	
	public TransactionDetails()
	{
		
	}

	public TransactionDetails(int transactionID, String transactionType, double transactionAmount,
			LocalDate transactionDate, LocalTime transactionTime, long accountNumber, double balanceAmount,
			long rAccountNumber) {
		
		this.transactionID = transactionID;
		this.transactionType = transactionType;
		this.transactionAmount = transactionAmount;
		this.transactionDate = transactionDate;
		this.transactionTime = transactionTime;
		this.accountNumber = accountNumber;
		this.balanceAmount = balanceAmount;
		this.rAccountNumber = rAccountNumber;
	}

	public int getTransactionID() {
		return transactionID;
	}

	public void setTransactionID(int transactionID) {
		this.transactionID = transactionID;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}

	public LocalTime getTransactionTime() {
		return transactionTime;
	}

	public void setTransactionTime(LocalTime transactionTime) {
		this.transactionTime = transactionTime;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public long getrAccountNumber() {
		return rAccountNumber;
	}

	public void setrAccountNumber(long rAccountNumber) {
		this.rAccountNumber = rAccountNumber;
	}

	@Override
	public String toString() {
		return "TransactionDetails [transactionID=" + transactionID + ", transactionType=" + transactionType
				+ ", transactionAmount=" + transactionAmount + ", transactionDate=" + transactionDate
				+ ", transactionTime=" + transactionTime + ", accountNumber=" + accountNumber + ", balanceAmount="
				+ balanceAmount + ", rAccountNumber=" + rAccountNumber + "]";
	}
	
	
	
	

}
