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

import entity.User;

public class UserDAO {
	
private final String url="jdbc:sqlserver://localhost:1433;databaseName=Account Management;encrypt=true;trustServerCertificate=true";
private String dbAccount;
private String dbPass;
//Constructor
public UserDAO() {
	loadDbConfig();
	try {
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		
	} catch (ClassNotFoundException e) {
		e.printStackTrace();
	}
}
private void loadDbConfig() {
    Properties props = new Properties();
    try (InputStream input = new FileInputStream("db.properties")) {
        props.load(input);
    } catch (IOException e) {
        e.printStackTrace();
    }
    this.dbAccount = props.getProperty("db.user", "sa");
    this.dbPass = props.getProperty("db.password", "");
}
//Get connection data method
private Connection getConnection() throws SQLException {
	return DriverManager.getConnection(url,dbAccount,dbPass);
}
// check login whether your account already exit ?
public boolean checkLogin(User user) {
	//prepare query statement 
	String selectSql="Select 1 from account2 where account=?";
	try(Connection conn=getConnection();
		PreparedStatement checkloginPstmt=conn.prepareStatement(selectSql);)
	{
		checkloginPstmt.setString(1,user.getAccount());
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
	try(Connection conn=getConnection();
		PreparedStatement checkloginPstmt=conn.prepareStatement(selectSql);
		PreparedStatement insertPstmt=conn.prepareStatement(insertSql);
		) {
		//set for check login pstmt
		checkloginPstmt.setString(1, user.getAccount());
		try(ResultSet rs=checkloginPstmt.executeQuery()){
			if(rs.next() && rs.getInt(1)>0) {
				return false;
			}
		}
		//set for insert pstmt

			insertPstmt.setString(1,user.getName());
			insertPstmt.setString(2, user.getAccount());
			insertPstmt.setString(3, user.getPassword());
			insertPstmt.setString(4, user.getGender());
			insertPstmt.setString(5, user.getCountry());
			
			return insertPstmt.executeUpdate()>0;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return false;
}
//For update
public boolean update(User user) {
	String updateSql="UPDATE ACCOUNT2 SET name=?,account=?,password=?,gender=?,country=? WHERE id=?";
	try(Connection conn=getConnection();
		PreparedStatement updatePstmt=conn.prepareStatement(updateSql)
		){
		updatePstmt.setString(1, user.getName());
		updatePstmt.setString(2, user.getAccount());
		updatePstmt.setString(3, user.getPassword());
		updatePstmt.setString(4, user.getGender());
		updatePstmt.setString(5, user.getCountry());
		updatePstmt.setInt(6, user.getId());
		return updatePstmt.executeUpdate()>0;
	} catch (Exception e) {
		e.printStackTrace();
	}
	return false;
	
}
//For delete
public boolean delete(int id){
	String deleteQuery="Delete account2 where id=?";
	try(Connection conn=getConnection();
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
	try(Connection conn=getConnection();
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
