<% 
Integer studentId =(Integer) session.getAttribute("sudentId");
if(studentId == null){
	response.sendRedirect("index.jsp");
}
%>
<h2>Welcome Student</h2>
<ul>
<li><a href="viewAttendanceStudent.jsp">View Attendance</a></li>
<li><a href="downLoadReport.jsp">Download Report</a></li>
</ul>
<a href="logout.jsp">Logout</a>