<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agro Expert Consultation</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f8f9fa;
        margin: 0;
        padding: 20px;
    }
    .booking-container {
        max-width: 600px;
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
        padding: 10px;
        border-radius: 5px;
        margin-bottom: 20px;
        text-align: center;
    }
    .form-group {
        margin-bottom: 15px;
    }
    label {
        display: block;
        margin-bottom: 5px;
        color: #555;
        font-weight: bold;
    }
    input[type="text"], input[type="tel"], select, textarea {
        width: 100%;
        padding: 10px;
        border: 1px solid #ddd;
        border-radius: 5px;
        box-sizing: border-box;
        font-size: 14px;
    }
    textarea {
        height: 100px;
        resize: vertical;
    }
    .btn {
        display: inline-block;
        padding: 10px 20px;
        margin: 5px;
        text-decoration: none;
        border-radius: 5px;
        border: none;
        cursor: pointer;
        font-size: 16px;
    }
    .btn-success {
        background-color: #28a745;
        color: white;
    }
    .btn-success:hover {
        background-color: #218838;
    }
    .btn-secondary {
        background-color: #6c757d;
        color: white;
    }
    .btn-secondary:hover {
        background-color: #545b62;
    }
    .btn-danger {
        background-color: #dc3545;
        color: white;
    }
    .btn-danger:hover {
        background-color: #c82333;
    }
    .navigation {
        text-align: center;
        margin-top: 20px;
    }
    .message {
        padding: 10px;
        margin: 15px 0;
        border-radius: 5px;
        text-align: center;
    }
    .message.success {
        background-color: #d4edda;
        color: #155724;
        border: 1px solid #c3e6cb;
    }
    .message.error {
        background-color: #f8d7da;
        color: #721c24;
        border: 1px solid #f5c6cb;
    }
</style>
</head>
<body>
   
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

    if(session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
    }
%>

<div class="booking-container">
    <h1>🌾 Book Agro Expert Consultation</h1>
    
    <div class="user-info">
        <p>Farmer: <strong>${sessionScope.username}</strong></p>
    </div>
    
    <% if(request.getAttribute("message") != null) { %>
        <div class="message <%= request.getAttribute("messageType") %>">
            <%= request.getAttribute("message") %>
        </div>
    <% } %>
    
    <form action="Booking" method="post">
        <div class="form-group">
            <label for="farmerName">Full Name:</label>
            <input type="text" id="farmerName" name="farmerName" value="${sessionScope.username}" readonly>
        </div>
        
        <div class="form-group">
            <label for="phone">Phone Number:</label>
            <input type="tel" id="phone" name="phone" required>
        </div>
        
        <div class="form-group">
            <label for="location">Farm Location:</label>
            <input type="text" id="location" name="location" placeholder="Village, District, State" required>
        </div>
        
        <div class="form-group">
            <label for="cropType">Crop Type:</label>
            <select id="cropType" name="cropType" required>
                <option value="">Select Crop</option>
                <option value="rice">Rice</option>
                <option value="wheat">Wheat</option>
                <option value="cotton">Cotton</option>
                <option value="sugarcane">Sugarcane</option>
                <option value="vegetables">Vegetables</option>
                <option value="fruits">Fruits</option>
                <option value="other">Other</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="problemType">Type of Problem:</label>
            <select id="problemType" name="problemType" required>
                <option value="">Select Problem Type</option>
                <option value="pest">Pest Control</option>
                <option value="disease">Plant Disease</option>
                <option value="soil">Soil Issues</option>
                <option value="irrigation">Irrigation Problems</option>
                <option value="fertilizer">Fertilizer Guidance</option>
                <option value="weather">Weather Related</option>
                <option value="other">Other</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="description">Problem Description:</label>
            <textarea id="description" name="description" placeholder="Please describe your farming problem in detail..." required></textarea>
        </div>
        
        <div class="form-group">
            <input type="submit" value="📞 Request Expert Consultation" class="btn btn-success">
        </div>
    </form>
    
    <div class="navigation">
        <a href="welcome.jsp" class="btn btn-secondary">🏠 Back to Home</a>
        
        <form action="Logout" method="get" style="display: inline;">
            <input type="submit" value="🚪 Logout" class="btn btn-danger">
        </form>
    </div>
</div>

</body>
</html>
