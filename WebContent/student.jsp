<%@ page import="com.portal.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null || !user.getRole().equals("STUDENT")){
        response.sendRedirect("index.jsp");
     }
%>

<!DOCTYPE html>
<html>
<head>
<title>Student Dashboard</title>
</head>
<body>
<h2>Welcome Student</h2>
<hr>
<ul> 
     <li>View Attendance</li>
     <li>Download Report</li>
</ul>
<a href="logout.jsp">Logout</a>
</body>
</html>