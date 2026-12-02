package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

public class Database {
	
	private static final String DB_URL="jdbc:sqlserver://localhost:1433;databaseName=Account Management;encrypt=true;trustServerCertificate=true";
	private static String DB_USERNAME;
	private static String DB_PASSWORD;
	
	//Tự động thực thi ngay lập tức ở lần đầu tiên chương trình chạm tới class Database
	static {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static void loadDbConfig() {
	    Properties props = new Properties();
	    try (InputStream input = new FileInputStream("db.properties")) {
	        props.load(input);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    DB_USERNAME = props.getProperty("db.user", "sa");
	    DB_PASSWORD = props.getProperty("db.password", "");
	}
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);
	}
	
	public static PreparedStatement createPreparedStatement(String query,
							Connection  connection,
							Object[]  params) throws SQLException{
		PreparedStatement statement=connection.prepareStatement(query);
		// Kiểm tra nếu mảng params có dữ liệu thì mới gán tham số
	    if (params != null) {
	        for (int i = 0; i < params.length; i++) {
	    // Lưu ý: chỉ số tham số trong JDBC bắt đầu từ 1, còn mảng bắt đầu từ 0 nên phải dùng (i + 1)
	            statement.setObject(i + 1, params[i]);
	        }
	    }
		return statement;
		
	}
}
