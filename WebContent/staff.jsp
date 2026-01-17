<%@ page import="com.portal.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if(user == null || !user.getRole().equals("STAFF")){
        response.sendRedirect("index.jsp");
     }
%>

<!DOCTYPE html>
<html>
<head>
<title>Staff Dashboard</title>
</head>
<body>
<h2>Welcome Staff</h2>
<hr>
<ul> 
     <li>Mark Student Attendance</li>
     <li>Update Attendance</li>
</ul>
<a href="logout.jsp">Logout</a>
</body>
</html>