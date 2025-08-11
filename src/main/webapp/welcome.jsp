<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f8f9fa;
        margin: 0;
        padding: 20px;
    }
    .welcome-container {
        max-width: 800px;
        margin: 0 auto;
        background-color: white;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    h1 {
        color: #28a745;
        text-align: center;
        margin-bottom: 20px;
    }
    .user-info {
        background-color: #d4edda;
        padding: 15px;
        border-radius: 5px;
        margin-bottom: 20px;
        text-align: center;
    }
    .navigation {
        text-align: center;
        margin: 20px 0;
    }
    .btn {
        display: inline-block;
        padding: 10px 20px;
        margin: 0 10px;
        text-decoration: none;
        border-radius: 5px;
        border: none;
        cursor: pointer;
        font-size: 16px;
    }
    .btn-primary {
        background-color: #007bff;
        color: white;
    }
    .btn-primary:hover {
        background-color: #0056b3;
    }
    .btn-danger {
        background-color: #dc3545;
        color: white;
    }
    .btn-danger:hover {
        background-color: #c82333;
    }
</style>
</head>
<body>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); //http 1.1

    if(session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
    }
%>

<div class="welcome-container">
    <h1>🎉 Welcome to the Application!</h1>
    
    <div class="user-info">
        <h3>Hello, <strong>${sessionScope.username}</strong>!</h3>
        <p>You have successfully logged into the system.</p>
    </div>
    
    <div class="navigation">
        <a href="booking.jsp" class="btn btn-primary">🌾 Book Agro Expert</a>
        
        <form action="Logout" method="get" style="display: inline;">
            <input type="submit" value="🚪 Logout" class="btn btn-danger">
        </form>
    </div>
</div>

</body>
</html>
