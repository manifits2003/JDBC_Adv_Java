package Online_table;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class InsertDataget {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://dpg-d8elons2m8qs7392g1m0-a.ohio-postgres.render.com/postgresql_ft5i?user=postgresql_ft5i_user&password=5sQD4cGQT1CP2h8QpSWpR0J36wSPDZks";
			Connection connection = DriverManager.getConnection(url);
			String sql = "call get_bill(?)";
			CallableStatement cs = connection.prepareCall(sql);
			cs.setInt(1,0);
			cs.registerOutParameter(1, Types.INTEGER);
			cs.execute();
			System.out.println("Bill :"+cs.getInt(1));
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
