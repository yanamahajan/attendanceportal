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

@WebServlet("/applyleave")
public class ApplyLeaveServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) 
			throws ServletException, IOException {
		
		int sid = Integer.parseInt(req.getParameter("studentid"));
		String reason = req.getParameter("reason");
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("INSERT INTO leavemst(student_id,reason,status)VALUES(?,?,'Pending')");
			ps.setInt(1, sid);
			ps.setString(2, reason);
			ps.executeUpdate();
			
			res.sendRedirect("studentDashboard.jsp");
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
