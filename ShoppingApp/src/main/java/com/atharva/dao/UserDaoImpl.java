package com.atharva.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletContext;

public class UserDaoImpl implements UserDao  {
	Connection connection;
	PreparedStatement psValidate;
	PreparedStatement psCreate;
	PreparedStatement psUpdate;
	
	public  UserDaoImpl(ServletContext application)
	{
		try {
			connection=(Connection)application.getAttribute("globalConnection");
			psValidate=connection.prepareStatement("select * from users where userName=? and password=?");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	@Override
	public boolean validateUser(String userName, String password) {
		
		try {
			psValidate.setString(1,userName);
			psValidate.setString(2,password);
			
			try(ResultSet result=psValidate.executeQuery())
			{
				if(result.next())
					return true;
				else
					return false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	@Override
	public boolean createNewUser(String userName, String password) {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public boolean updatePassword(String userNmae, String password) {
		// TODO Auto-generated method stub
		return false;
	}
	
	
}
