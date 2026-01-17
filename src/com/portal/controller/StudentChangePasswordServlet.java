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
@WebServlet("/studentchangePassword")
public class StudentChangePasswordServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) 
			throws ServletException, IOException {
		
		int sid = Integer.parseInt(req.getParameter("studentid"));
		String pass = req.getParameter("newpassword");
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("UPDATE studentmst SET password=? WHERE student_id=?");
			ps.setString(1, pass);
			ps.setInt(2, sid);
			ps.executeUpdate();
			
			res.sendRedirect("studentDashboard.jsp");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
