<%@ page import="com.portal.model.User"%>
<%
     User user = (User) session.getAttribute("user");
     if(user == null || !user.getRole().equals("ADMIN")){
     response.sendRedirect("index.jsp");
     
    }
%>

<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>
</head>
<body>

<h2>Welcome Admin</h2>
<hr>


<ul>
     <li>Add Staff</li>
     <li>View Attendance Reports</li>
     <li>Manage Users</li>
</ul>
<a href="logout.jsp">Logout</a>

</body>
</html>