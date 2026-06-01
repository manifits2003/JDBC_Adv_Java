package learning_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
			Connection connection = DriverManager.getConnection(url);
			String sql = "create table Employee (id integer primary key, name character varying, mobile bigint)";
			Statement statement = connection.createStatement();
			statement.execute(sql);
			System.out.println("Table has been created");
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
