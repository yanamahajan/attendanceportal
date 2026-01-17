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

@WebServlet("/AddBranchServlet")
public class AddBranchServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	       throws ServletException, IOException {
		String branch = req.getParameter("branch");
		
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = 
					con.prepareStatement("INSERT INTO branchmst(branch_name) VALUES(?)");
			ps.setString(1,branch);
			ps.executeUpdate();
			res.sendRedirect("adminDashboard.jsp");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
	