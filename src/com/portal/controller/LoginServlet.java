package com.portal.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.portal.dao.LoginDAO;
import com.portal.model.User;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet{
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException{
		
		String uname = request.getParameter("username");
		String pass = request.getParameter("password");
		
		LoginDAO dao = new LoginDAO();
		User user = dao.validate(uname,pass);
		
		if(user != null) {
			HttpSession session = request.getSession();
			session.setAttribute("user",user);
			
			if(user.getRole().equals("ADMIN"))
				response.sendRedirect("admin.jsp");
			else if(user.getRole().equals("STAFF"))
				response.sendRedirect("staff.jsp");
			else
				response.sendRedirect("student.jsp");
		}else {
			response.sendRedirect("error.jsp");
		}
	}
}

