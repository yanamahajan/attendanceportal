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
@WebServlet("/takeAttendance")
public class TakeAttendanceServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) 
			throws ServletException, IOException {
		
		int studentId = Integer.parseInt(req.getParameter("studentid"));
		String status = req.getParameter("status");
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("INSERT INTO attendancemst(student_id,att_date,status)VALUES(?,CURDATE(),?)");
			ps.setInt(1, studentId);
			ps.setString(2, status);
			ps.executeUpdate();
			
			res.sendRedirect("staffDashboard.jsp");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}