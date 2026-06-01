package Product_java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateProductData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/Product_details?user=postgres&password=root";
			Connection connection = DriverManager.getConnection(url);
			String sql = "create table Employee (id integer primary key, name character varying,mobile bigint)";
			Statement statement = connection.createStatement();
			statement.execute(sql);
			System.out.println("Create the Table");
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
