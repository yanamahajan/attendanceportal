<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Attendance Portal-Login</title>
<style>
   body {
       font-family:Arial;
       background-color:#f2f2f2;
   }
   .login-box{
      width:300px;
      margin:100px auto;
      padding:20px;
      background:white;
      border-radius:5px;
      box-shadow:0 0 10px grey;     
   }
   input{
      width:100%;
      padding:8px;
      margin:8px 0;
   }
   input[type=submit]{
      background:#007BFF;
      color:white;
      border:none;
      cursor:pointer;
   }
</style>
</head>
<body>

<div class="login-box">
     <h2 align="center">Login</h2>
     <form action="login" method="post">
        <label>Username</label>
        <input type="text" name="username" required>
        
        <label>	Password</label>
        <input type="password" name="password" required>
        
        <input type="submit" value="Login">
     </form>
</div>

</body>
</html>