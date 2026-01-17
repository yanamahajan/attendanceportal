package com.portal.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.portal.dao.DBConnection;

@WebServlet("/changePassword")
public class ChangePasswordServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) 
			throws ServletException, IOException {
		
		String staff = req.getParameter("staffname");
		String pass = req.getParameter("newpassword");
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("UPDATE staffmst SET password=? WHERE staff_name=?");
			ps.setString(1, pass);
			ps.setString(2, staff);
			ps.executeUpdate();
			
			res.sendRedirect("staffDashboard.jsp");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
