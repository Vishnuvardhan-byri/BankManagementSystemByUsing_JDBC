package org.bank.dto;

import java.sql.Date;

public class CustomerDetails {
	
	private int customerId;
	private String customerName;
	private String customerEmailId;
	private String customerGender;
	private long mobileNumber;
	private long aadharNumber;
	private String panNumber;
	private Date dateOfBirth;
	private String customerAddress;
	private double customerAmount;
	private long accountNumber;
	private int pinNumber;
	private String ifscCode;
	private String status;
	
	public CustomerDetails() {
		
	}

	public CustomerDetails(int customerId, String customerName, String customerEmailId, String customerGender,
			long mobileNumber, long aadharNumber, String panNumber, Date dateOfBirth, String customerAddress,
			double customerAmount, long accountNumber, int pinNumber, String ifscCode, String status) {
		
		this.customerId = customerId;
		this.customerName = customerName;
		this.customerEmailId = customerEmailId;
		this.customerGender = customerGender;
		this.mobileNumber = mobileNumber;
		this.aadharNumber = aadharNumber;
		this.panNumber = panNumber;
		this.dateOfBirth = dateOfBirth;
		this.customerAddress = customerAddress;
		this.customerAmount = customerAmount;
		this.accountNumber = accountNumber;
		this.pinNumber = pinNumber;
		this.ifscCode = ifscCode;
		this.status = status;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmailId() {
		return customerEmailId;
	}

	public void setCustomerEmailId(String customerEmailId) {
		this.customerEmailId = customerEmailId;
	}

	public String getCustomerGender() {
		return customerGender;
	}

	public void setCustomerGender(String customerGender) {
		this.customerGender = customerGender;
	}

	public long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public long getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(long aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public double getCustomerAmount() {
		return customerAmount;
	}

	public void setCustomerAmount(double customerAmount) {
		this.customerAmount = customerAmount;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getPinNumber() {
		return pinNumber;
	}

	public void setPinNumber(int pinNumber) {
		this.pinNumber = pinNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "CustomerDetails [customerId=" + customerId + ", customerName=" + customerName + ", customerEmailId="
				+ customerEmailId + ", customerGender=" + customerGender + ", mobileNumber=" + mobileNumber
				+ ", aadharNumber=" + aadharNumber + ", panNumber=" + panNumber + ", dateOfBirth=" + dateOfBirth
				+ ", customerAddress=" + customerAddress + ", customerAmount=" + customerAmount + ", accountNumber="
				+ accountNumber + ", pinNumber=" + pinNumber + ", ifscCode=" + ifscCode + ", status=" + status + "]";
	}

}
