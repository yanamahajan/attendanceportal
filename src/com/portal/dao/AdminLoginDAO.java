package com.portal.dao;

import java.sql.*;

public class AdminLoginDAO {
	public static boolean validate(String u, String p) {
		boolean status = false;
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("SELECT * FROM adminmst WHERE username=? AND password=?");
			ps.setString(1, u);
			ps.setString(2, p);
			ResultSet rs = ps.executeQuery();
			status= rs.next();
	}catch (Exception e) {
		e.printStackTrace();
	}
		return status;
	}

}
