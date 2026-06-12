package learning_JDBC;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InsertdataFind {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5432/Product_details?user=postgres&password=root";
			Connection connection = DriverManager.getConnection(url);
			String sql = "select stars_with(?)";
			CallableStatement cs = connection.prepareCall(sql);
			cs.setString(1, "M");
			ResultSet rs=cs.executeQuery();
			rs.next();
			System.out.println("Count:"+rs.getInt(1));
			connection.close();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
