package jdbcdemo2;

import java.sql.*;
public class Ride {

	public static void main(String[] args) {
		
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","zipporahzariah");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM pupils");
			while (rs.next()) {
				System.out.println(rs.getString("Pupil_ID") + " " + rs.getString("Last_Name") + " " + rs.getString("First_Name") + " -  " + rs.getString("Class") + " - " + rs.getString("PassOutYear"));
			}
		}
		catch(Exception exe) {
			exe.printStackTrace();
		}
	}

}
