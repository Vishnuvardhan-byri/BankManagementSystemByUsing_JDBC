package org.bank.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;

import org.bank.dto.TransactionDetails;
import org.bank.util.JdbcConnections;

public class TransactionDAO {
	
	private static final String inserting_TransactionDetails_Into_DB =
			"insert into transaction_details (Transaction_Type,"
			+ " Transaction_Amount, Transaction_Date, Transaction_Time, "
			+ "Account_Number, Balance_Amount, R_Account_Number) values (?,?,?,?,?,?,?)";
	
	
	public boolean insertingTransactionDetailsIntoDatabase(TransactionDetails trDetails)
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(inserting_TransactionDetails_Into_DB);
			pStatement.setString(1, trDetails.getTransactionType());
			pStatement.setDouble(2, trDetails.getTransactionAmount());
			pStatement.setDate(3, Date.valueOf(trDetails.getTransactionDate()));
			pStatement.setTime(4, Time.valueOf(trDetails.getTransactionTime()));
			pStatement.setLong(5, trDetails.getAccountNumber());
			pStatement.setDouble(6, trDetails.getBalanceAmount());
			pStatement.setLong(7, trDetails.getrAccountNumber());
			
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
	
	
	private static final String getting_Customer_Statement = "select * from transaction_details where Account_Number=?";
	
	public ArrayList<TransactionDetails> gettingCustomerStatementByAccountNumber(long accountNumber) {

		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(getting_Customer_Statement);
			pStatement.setLong(1, accountNumber);
			ResultSet resultSet = pStatement.executeQuery();
			
			if(resultSet.isBeforeFirst())
			{
				ArrayList<TransactionDetails> allTransactionDetails = new ArrayList<TransactionDetails>();
				while(resultSet.next())
				{
					TransactionDetails transactionDetails = new TransactionDetails();
					
					transactionDetails.setTransactionID(resultSet.getInt("Transaction_Id"));
					transactionDetails.setTransactionType(resultSet.getString("Transaction_Type"));
					transactionDetails.setTransactionAmount(resultSet.getDouble("Transaction_Amount"));
					
					transactionDetails.setTransactionDate(resultSet.getDate("Transaction_Date").toLocalDate());
					transactionDetails.setTransactionTime(resultSet.getTime("Transaction_Time").toLocalTime());
					
					transactionDetails.setAccountNumber(resultSet.getLong("Account_Number"));
					transactionDetails.setBalanceAmount(resultSet.getDouble("Balance_Amount"));
					transactionDetails.setrAccountNumber(resultSet.getLong("R_Account_Number"));
					
					allTransactionDetails.add(transactionDetails);
				}
				return allTransactionDetails;
			}
			else
				return null;
		}
		catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	
	
	
	
	
	
	
	

}
