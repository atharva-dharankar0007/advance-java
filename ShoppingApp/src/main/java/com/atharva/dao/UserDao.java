package com.atharva.dao;

public interface UserDao {
	public boolean validateUser(String userName,String password);
	public boolean createNewUser(String userName,String password);
	public boolean updatePassword(String userNmae,String password);
}
