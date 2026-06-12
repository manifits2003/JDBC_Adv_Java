package Online_table;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDataUsingBatch {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://dpg-d8elons2m8qs7392g1m0-a.ohio-postgres.render.com/postgresql_ft5i?user=postgresql_ft5i_user&password=5sQD4cGQT1CP2h8QpSWpR0J36wSPDZks";
			Connection connection = DriverManager.getConnection(url);
			String sql = "insert into employees values(?,?,?,?,?)";
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, 101);
			ps.setString(2, "Mani");
			ps.setDouble(3, 65.2);
			ps.setDate(4, Date.valueOf("2003-12-09"));
			ps.setLong(5, 9638527410l);
			ps.addBatch();
			ps.setInt(1, 102);
			ps.setString(2, "Mani");
			ps.setDouble(3, 65.2);
			ps.setDate(4, Date.valueOf("2003-12-09"));
			ps.setLong(5, 9638527410l);
			ps.addBatch();
			ps.setInt(1, 103);
			ps.setString(2, "Mani");
			ps.setDouble(3, 65.2);
			ps.setDate(4, Date.valueOf("2003-12-09"));
			ps.setLong(5, 9638527410l);
			ps.addBatch();
			ps.setInt(1, 104);
			ps.setString(2, "Mani");
			ps.setDouble(3, 65.2);
			ps.setDate(4, Date.valueOf("2003-12-09"));
			ps.setLong(5, 9638527410l);
			ps.addBatch();
			ps.setInt(1, 105);
			ps.setString(2, "Mani");
			ps.setDouble(3, 65.2);
			ps.setDate(4, Date.valueOf("2003-12-09"));
			ps.setLong(5, 9638527410l);
			ps.addBatch();
			ps.executeBatch();
			System.out.println("Data is Stored!");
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
