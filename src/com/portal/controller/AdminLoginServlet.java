package com.portal.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.portal.dao.AdminLoginDAO;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
	       throws ServletException, IOException {
		String u = req.getParameter("username");
		String p = req.getParameter("password");
		
		if(AdminLoginDAO.validate(u,p)) {
			HttpSession s = req.getSession();
			s.setAttribute("admin", u);
			res.sendRedirect("adminDashboard.jsp");
		}else {
			res.sendRedirect("error.jsp");
		}
	}
}
	