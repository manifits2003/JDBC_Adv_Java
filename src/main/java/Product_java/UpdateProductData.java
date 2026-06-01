package Product_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateProductData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/Product_details?user=postgres&password=root";
			Connection connection = DriverManager.getConnection(url);
			String sql = "Update Employee SET salary=5000 Where id=101";
			Statement statement = connection.createStatement();
			statement.execute(sql);
			System.out.println("Update the Table");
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
