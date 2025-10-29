package org.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.bank.util.JdbcConnections;

public class AdminDAO {
	
	private static final String admin_login_Query = "select * from admin_details where Admin_Emailid = ? and Admin_Password = ?";
	
	//private static final String select_all_pending_details = "select * from customer_details where ";
	
	public boolean selectAdminDetailsByUsingMailIdAndPassword(String email, String password)
	{
		try {
			Connection conn = JdbcConnections.forMySqlDatabaseConnection();
			PreparedStatement pStatement = conn.prepareStatement(admin_login_Query);
			pStatement.setString(1, email);
			pStatement.setString(2, password);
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

}
