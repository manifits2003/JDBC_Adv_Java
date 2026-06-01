package GiveData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class giveData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			//manimNI
			String url = "jdbc:postgresql://localhost:5432/Product_details?user=postgres&password=root";
			Connection connection = DriverManager.getConnection(url);
			String sql = "insert into employee values(?,?,?,?)";
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}