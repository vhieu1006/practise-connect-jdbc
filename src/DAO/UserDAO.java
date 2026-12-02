package DAO;

import java.awt.List;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;

import config.Database;
import entity.User;

public class UserDAO {
//Constructor
public UserDAO() {
	Database.loadDbConfig();;
}

// check login whether your account already exit ?
public boolean checkLogin(User user) {
	//prepare query statement 
	String selectSql="Select 1 from account2 where account=? and password=?";
	try(Connection conn=Database.getConnection();
		PreparedStatement checkloginPstmt=conn.prepareStatement(selectSql);)
	{
		checkloginPstmt.setString(1,user.getAccount());
		checkloginPstmt.setString(2,user.getPassword());
		try(ResultSet rs=checkloginPstmt.executeQuery()){
			if(rs.next()) {
				return rs.getInt(1)>0;
			}
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return false;
}

public boolean doRegister(User user) {
	String insertSql="Insert into account2 (name,account,password,gender,country) "
			+ "values(?,?,?,?,?) ";
	String selectSql="Select 1 from account2 where account=?";
	
	Object[] registerParams= {
			user.getName(),
			user.getAccount(),
			user.getPassword(),
			user.getGender(),
			user.getCountry()
			};
	Object[] loginParams= {
			user.getAccount()
	};
	
	try(Connection conn=Database.getConnection();
		PreparedStatement checkloginPstmt=Database.createPreparedStatement(selectSql, conn, loginParams);
		PreparedStatement insertPstmt=Database.createPreparedStatement(insertSql, conn, registerParams);
		) {
		//set for check login pstmt
		try(ResultSet rs=checkloginPstmt.executeQuery()){
			if(rs.next() && rs.getInt(1)>0) {
				return false;
			}
		}
			return insertPstmt.executeUpdate()>0;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return false;
}
//For update
public boolean update(User user) {
	String updateQuery="UPDATE ACCOUNT2 SET name=?,account=?,password=?,gender=?,country=? WHERE id=?";
	
	Object[] updateParams= {
			user.getName(),
			user.getAccount(),
			user.getPassword(),
			user.getGender(),
			user.getCountry(),
			user.getId()
			};
	
	try(Connection conn=Database.getConnection();
		PreparedStatement updatePstmt=Database.createPreparedStatement(updateQuery, conn, updateParams)
		){
		
		return updatePstmt.executeUpdate()>0;
	} catch (SQLException e) {
//		System.err.println("Database error: "+e.getMessage());
		e.printStackTrace();
	}
	return false;
	
}
//For delete
public boolean delete(int id){
	String deleteQuery="Delete account2 where id=?";
	try(Connection conn=Database.getConnection();
		PreparedStatement deletePstmt=conn.prepareStatement(deleteQuery);
			) {
		deletePstmt.setInt(1, id);
		return deletePstmt.executeUpdate()>0;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return false;
}
//getAllUser
public ArrayList<User> getAllUsers() {
	ArrayList<User> list = new ArrayList<>();
	String selectQuery="Select id,name,account,password,gender,country from account2  ";
	try(Connection conn=Database.getConnection();
		PreparedStatement pstmt=conn.prepareStatement(selectQuery);	
		){
		//Result set to get data
		try(ResultSet rs=pstmt.executeQuery()){
			while(rs.next()) {
				User user=new User(rs.getInt("id"),
								   rs.getString("name"),
								   rs.getString("account"),
								   rs.getString("password"),
								   rs.getString("gender"),
								   rs.getString("country")
						);
				list.add(user);
			}
		}
		return list;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return null;
}

}
