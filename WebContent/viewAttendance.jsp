<%@ page import="java.sql.*,com.portal.dao.DBConnection"%>
<%
     Integer sid= (Integer) session.getAttribute("studentId");
     if(sid == null) {
    	 out.println("<h3>Session expired. Please login again.</h3>");
    	 return;
     }
%>

<h2>Attendance Report</h2>
<table border="1" cellpadding="8" cellspacing="0">
<tr style="background-color:#f2f2f2;">
     <th>Student ID</th>
     <th>Date</th>
     <th>Status</th>
</tr>
<%
Connection con = DBConnection.getConnection();
PreparedStatement ps =
    con.preparestatement("SELECT * FROM attendancemst WHERE student_id=?");
ps.setInt(1, sid);

ResultSet rs = ps.executeQuery();

boolean found = false;

while(rs.next()){
	found = true;
%>
<tr>
    <td><%= rs.getInt("student_id") %></td>
    <td><%= rs.getDate("att_date") %></td>
    <td><%= rs.getString("status") %></td>
</tr>
<% }

if(!found){
%>
<tr>
  <td colspan="3" align="center">No attendance record found</td>
</tr>
<%} %>
</table>