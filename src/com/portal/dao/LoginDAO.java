package com.portal.dao;

import java.sql.*;
import com.portal.model.User;

public class LoginDAO{
	public User validate(String uname, String pass) {
		User user = null;
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = 
					con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
			ps.setString(1, uname);
			ps.setString(2, pass);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				user = new User();
				user.setUsername(rs.getString("username"));
				user.setRole(rs.getString("role"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}
}