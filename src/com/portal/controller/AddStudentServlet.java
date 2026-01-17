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

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		String name = req.getParameter("studentname");
		int branch = Integer.parseInt(req.getParameter("branchid"));
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps =
					con.prepareStatement("INSERT INTO studentmst(student_name,branch_id)VALUES(?,?)");
			ps.setString(1,name);
			ps.setInt(2, branch);
			ps.executeUpdate();
			
			res.sendRedirect("staffDashboard.jsp");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}