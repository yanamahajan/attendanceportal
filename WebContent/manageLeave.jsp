<%@ page import="java.sql.*,com.portal.dao.DBConnection" %>

<h2>Leave Requests</h2>

<table border="1">
<tr>
<th>Staff</th>
<th>Reason</th>
<th>Status</th>
</tr>

<%
Connection con = DBConnection.getConnection();
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM leavemst");

while(rs.next()){
%>
<tr>
<td><%= rs.getString("staff_name") %></td>
<td><%= rs.getString("reason") %></td>
<td><%= rs.getString("status") %></td>
</tr>
<%} %>
</table>