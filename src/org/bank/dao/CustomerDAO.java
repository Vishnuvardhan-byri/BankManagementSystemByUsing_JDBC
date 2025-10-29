package org.bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.bank.dto.CustomerDetails;
import org.bank.service.CustomerService;
import org.bank.util.JdbcConnections;

public class CustomerDAO {
	
	private static final String insertCustomerDetails = "insert into customer_details (Customer_name, Customer_EmailId,"
			+ " Customer_Gender, Customer_Mobile_Number, Customer_AadharNumber, Customer_PanNumber,"
			+ " Customer_DOB, Customer_Address, Customer_Amount, Customer_Status) values(?,?,?,?,?,?,?,?,?,?)";
	
	
	public boolean insertCustomerDetails(CustomerDetails customerDetails)
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(insertCustomerDetails);
			/* I am Inserting Or Setting Customer data which is present in customerDetails into the database by setters
			 * by getting data from the customerDetails by using getters..*/
			
			pStatement.setString(1, customerDetails.getCustomerName());
			pStatement.setString(2, customerDetails.getCustomerEmailId());
			pStatement.setString(3, customerDetails.getCustomerGender());
			pStatement.setLong(4, customerDetails.getMobileNumber());
			pStatement.setLong(5, customerDetails.getAadharNumber());
			pStatement.setString(6, customerDetails.getPanNumber());
			pStatement.setDate(7, customerDetails.getDateOfBirth());
			pStatement.setString(8, customerDetails.getCustomerAddress());
			pStatement.setDouble(9, customerDetails.getCustomerAmount());
			pStatement.setString(10, "Pending");
			
			int rowsAffectedInDataBase = pStatement.executeUpdate();
			if(rowsAffectedInDataBase !=0)
				return true;
			else
				return false;
			
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	private static final String displaying_All_Customer_Details_To_Admin = "select * from customer_details";
	
	public void displayAllCustomerDetailsToAdmin() {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(displaying_All_Customer_Details_To_Admin);
			ResultSet resultSet = pStatement.executeQuery();
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					System.out.println("Customer Name :"+resultSet.getString("Customer_name"));
					System.out.println("Customer MailId :"+resultSet.getString("Customer_EmailId"));
					System.out.println("Customer MobileNumber :"+resultSet.getLong("Customer_Mobile_Number"));
					System.out.println("Customer AadharNumber :"+resultSet.getLong("Customer_AadharNumber"));
					System.out.println("Customer PanNumber :"+resultSet.getString("Customer_PanNumber"));
					System.out.println("Customer Gender :"+resultSet.getString("Customer_Gender"));
					System.out.println("Customer DateOf Birth :"+resultSet.getDate("Customer_DOB"));
					System.out.println("Customer Address :"+resultSet.getString("Customer_Address"));
					System.out.println("Customer Account Number :"+resultSet.getLong("Customer_Account_Number"));
					System.out.println("Customer Pin Number :"+resultSet.getInt("Customer_PIN"));
					System.out.println("Customer IFSC Code :"+resultSet.getString("Customer_IFSC_Code"));
					System.out.println("Customer Amount :"+resultSet.getDouble("Customer_Amount"));
					System.out.println("Customer Status :"+resultSet.getString("Customer_Status"));
					System.out.println("*********-------------***********------------*********");
				}
			}
			else
				System.out.println("No Customers Data...");
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}
	
	private static final String selectAllTheCustomer_Details = "select * from customer_details";
	
	public ArrayList<CustomerDetails> getAllCustomerDetails()
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(selectAllTheCustomer_Details);
			ResultSet resultSet = pStatement.executeQuery();
			// Now my Database Details are Stored in ResultSet Interface
			
			ArrayList<CustomerDetails> listOfCustomers = new ArrayList<CustomerDetails>();
			
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					CustomerDetails customerDetails = new CustomerDetails();
					
					customerDetails.setAadharNumber(resultSet.getLong("Customer_AadharNumber"));
					customerDetails.setCustomerEmailId(resultSet.getString("Customer_EmailId"));
					customerDetails.setMobileNumber(resultSet.getLong("Customer_Mobile_Number"));
					customerDetails.setPanNumber(resultSet.getString("Customer_PanNumber"));
					
					listOfCustomers.add(customerDetails);
				}
				return listOfCustomers;
			}
			else
				return null;
		}
		catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	}
	
	private static final String selecting_Customer_details_byStatus = "select * from customer_details where Customer_Status=?";
	
	public ArrayList<CustomerDetails> selectAllCustomerDetailsByUsingStatus() {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(selecting_Customer_details_byStatus);
			pStatement.setString(1, "Pending");
			ResultSet resultSet = pStatement.executeQuery();
			
			ArrayList<CustomerDetails> allCustomers = new ArrayList<CustomerDetails>();
			
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					CustomerDetails customerDetails = new CustomerDetails();
					
					customerDetails.setCustomerName(resultSet.getString("Customer_name"));
					customerDetails.setStatus(resultSet.getString("Customer_Status"));
					customerDetails.setCustomerGender(resultSet.getString("Customer_Gender"));
					customerDetails.setDateOfBirth(resultSet.getDate("Customer_DOB"));
					customerDetails.setCustomerAddress(resultSet.getString("Customer_Address"));
					customerDetails.setCustomerAmount(resultSet.getDouble("Customer_Amount"));
					customerDetails.setAadharNumber(resultSet.getLong("Customer_AadharNumber"));
					customerDetails.setCustomerEmailId(resultSet.getString("Customer_EmailId"));
					customerDetails.setMobileNumber(resultSet.getLong("Customer_Mobile_Number"));
					customerDetails.setPanNumber(resultSet.getString("Customer_PanNumber"));
					allCustomers.add(customerDetails);
				}
				return allCustomers;
			}
			else
				return null;
		}
		catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	}
	
	private static final String updating_customer_details = "update customer_details set Customer_Account_Number=? , Customer_PIN = ?,"
			+ " Customer_IFSC_Code = ?, Customer_Status = ? where Customer_EmailId = ?";
	
	public boolean updatingAccNumPinNumberIFSCAndStatus(CustomerDetails customerDetails)
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(updating_customer_details);
	// My above Query is incomplete with placeholders so I have to complete the query by assigning values at the placeholder..
			pStatement.setLong(1, customerDetails.getAccountNumber());
			pStatement.setInt(2, customerDetails.getPinNumber());
			pStatement.setString(3, customerDetails.getIfscCode());
			pStatement.setString(4, customerDetails.getStatus());
			pStatement.setString(5, customerDetails.getCustomerEmailId());
			
			int rowsAffectedInDatabase = pStatement.executeUpdate();
			if(rowsAffectedInDatabase !=0)
				return true;
			else
				return false;
			
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	private static final String customer_login = "select * from customer_details where"
			+ " Customer_EmailId=? Or Customer_Mobile_Number=?";
	
	public CustomerDetails customerLoginByUsingMailIDOrMobileNumber(String email)   // 203 line
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(customer_login);
			pStatement.setString(1, email);
			pStatement.setString(2, email);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.next())
			{
				CustomerDetails customerDetails = new CustomerDetails();
				customerDetails.setStatus(resultSet.getString("Customer_Status"));
				customerDetails.setAccountNumber(resultSet.getInt("Customer_Account_Number"));
//				String customer_status = resultSet.getString("Customer_Status");
				return customerDetails; 
			}
			else
				return null;
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	private static final String selecting_customer_details_By_PIN_for_login = "select * from customer_details where "
			+ "(Customer_EmailId =? Or Customer_Mobile_Number=?) and Customer_PIN=?";
	
	public boolean selectCustomerDetailsByUsingPIN(String email ,int pinNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(selecting_customer_details_By_PIN_for_login);
			pStatement.setString(1, email);
			pStatement.setString(2, email);
			pStatement.setInt(3, pinNumber);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.next())
			{
				return true;
			}
			else
			   return false;
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
			
	}
	
	private static final String selecting_CD_ByUsing_Acc_Number = "select * from customer_details where Customer_Account_Number=?";
	
	public CustomerDetails selectingCustomerDetailsByUsingAccountNumber(long accountNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(selecting_CD_ByUsing_Acc_Number);
			pStatement.setLong(1, accountNumber);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.next())
			{
				CustomerDetails cDetails = new CustomerDetails();
				cDetails.setCustomerAmount(resultSet.getDouble("Customer_Amount"));
				return cDetails;
			}
			else
				return null;
		}
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	private static final String updating_Balance_Amount_Into_Database = "update customer_details set Customer_Amount=? where Customer_Account_Number=?";
	
	public boolean updateBalanceAmountIntoTheDatabseByUsingAccNumber(double balanceAmount , long accountNumber) {
		
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(updating_Balance_Amount_Into_Database);
			pStatement.setDouble(1, balanceAmount);
			pStatement.setLong(2, accountNumber);
			int rowsAffectedInDB = pStatement.executeUpdate();
			
			if(rowsAffectedInDB !=0)
				return true;
			else
				return false;
		}
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}

	}
	
	
	private static final String select_CD_for_Deposit_Operation = "select * from customer_details where Customer_Account_Number=?";
	
	public CustomerDetails selectingCustomerDetailsByUsingAccNumber(long accountNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(select_CD_for_Deposit_Operation);
			pStatement.setLong(1, accountNumber);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.next())
			{
				/* cDetails = new CustomerDetails();
				cDetails.setCustomerEmailId(resultSet.getString("Customer_EmailId"));
				cDetails.setPinNumber(resultSet.getInt("Customer_PIN"));
				return cDetails;*/
				CustomerDetails cDetails = new CustomerDetails();
				cDetails.setCustomerAmount(resultSet.getDouble("Customer_Amount"));
				return cDetails;
			}
			else
				return null;
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	private static final String updating_Deposit_Amount_Into_DB = "update customer_details set Customer_Amount=? where Customer_Account_Number=?";
	
	public boolean updatingDepositAmountIntoTheDatabase(double amountAfterDeposit, long accountNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(updating_Deposit_Amount_Into_DB);
			pStatement.setDouble(1, amountAfterDeposit);
			pStatement.setLong(2, accountNumber);
			int rowsAffectedInDB = pStatement.executeUpdate();
			
			if(rowsAffectedInDB !=0)
				return true;
			else
				return false;
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
		
	}
	
	private static final String query_For_Changing_PIN = "select * from customer_details where Customer_Account_Number=?";
	
	public boolean toChangeCustomerPIN(long accountNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(query_For_Changing_PIN);
			pStatement.setLong(1, accountNumber);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.next())
				return true;
			else
				return false;
			
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}

	}
	
	
	private static final String update_New_PIN = "update customer_details set Customer_PIN=? where Customer_Account_Number=?";
	
	public boolean updatingCustomerPINByUsingAccountNumber(int pin, long accountNumber) {
		
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(update_New_PIN);
			pStatement.setInt(1, pin);
			pStatement.setLong(2, accountNumber);
			int rowsAffectedInDB = pStatement.executeUpdate();
			
			if(rowsAffectedInDB !=0)
				return true;
			else
				return false;
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	
	
	
	
	

}
