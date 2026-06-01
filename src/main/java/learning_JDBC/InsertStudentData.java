package learning_JDBC;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.DriverManager;
import java.util.Properties;

public class InsertStudentData {
	public static void main(String[] args) {
		try {
			FileInputStream fis = new FileInputStream("src/main/java/learning_JDBC/JDBC_info.properties");
			Properties properties = new Properties();
			properties.load(fis);
			String driver=properties.getProperty("driver");
			Class.forName(driver);
			String url = properties.getProperty("url");
			Connection connection = DriverManager.getConnection(url,properties);
			//step-3:
			String sql="insert into student values(106,'Murali',60,true,'2005-05-02',420)";
			Statement statement=connection.createStatement();
			//step-04:
			statement.execute(sql);
			//step-05
			connection.close();
			System.out.println("Data Save Successfully");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
