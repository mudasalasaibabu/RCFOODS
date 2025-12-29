<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ page import="com.rcfood.model.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background-color: #f8f9fa;
}

.profile-header {
    background-color: #2f6e85;
    color: white;
    padding: 30px 40px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.profile-header h2 {
    margin: 0;
    font-size: 28px;
}

.profile-header span {
    font-size: 16px;
    font-weight: 300;
}

.edit-btn {
    background: transparent;
    border: 1px solid white;
    padding: 8px 16px;
    color: white;
    font-weight: bold;
    cursor: pointer;
    border-radius: 5px;
}

.edit-btn:hover {
    background: white;
    color: #2f6e85;
}

.container {
    display: flex;
    margin-top: 0;
}

.sidebar {
    width: 250px;
    padding: 20px;
    height: calc(100vh - 80px);
    display: flex;
    justify-content: center;
    align-items: start;
    background: transparent;
}

.sidebar-box {
    width: 100%;
    background: #eef2f5;
    box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
    border-radius: 10px;
    padding: 20px 0;
}

.sidebar-box ul {
    list-style: none;
    padding: 0;
    margin: 0;
}

.sidebar-box ul li {
    padding: 15px 25px;
    display: flex;
    align-items: center;
    gap: 15px;
    font-size: 16px;
    font-weight: bold;
    cursor: pointer;
    color: #333;
    border-radius: 8px;
    transition: background 0.3s;
}

.sidebar-box ul li:hover {
    background: #dfe6eb;
}

.logout {
    margin-top: 20px;
    text-align: center;
}

.logout a {
    display: inline-block;
    background: #d9534f;
    color: white;
    padding: 10px 20px;
    font-weight: bold;
    border-radius: 5px;
    text-decoration: none;
}

.logout a:hover {
    background: #c9302c;
}

.content {
    flex: 1;
    padding: 40px;
    text-align: center;
}

.content img {
    width: 120px;
    margin-top: 40px;
}
</style>
</head>
<body>

<%
User currentUser = (User) session.getAttribute("CurrentUser");
%>

<div class="profile-header">
    <div>
        <h2><%= (currentUser != null) ? currentUser.getUserName() : "Guest" %></h2>
        <span><%= (currentUser != null) ? currentUser.getPhoneNo() : "" %></span>
    </div>
    <button class="edit-btn">EDIT PROFILE</button>
</div>

<div class="container">
    <div class="sidebar">
        <div class="sidebar-box">
            <ul>
                <li><i class="fa-solid fa-box"></i> Orders</li>
                <li><i class="fa-solid fa-crown"></i> Premium</li>
                <li><i class="fa-solid fa-heart"></i> Favourites</li>
                <li><i class="fa-solid fa-credit-card"></i> Payments</li>
                <li><i class="fa-solid fa-location-dot"></i> Addresses</li>
                <li><i class="fa-solid fa-gear"></i> Settings</li>
            </ul>
            <div class="logout">
                <a href="LogoutServlet"><i class="fa-solid fa-right-from-bracket"></i> Logout</a>
            </div>
        </div>
    </div>

    <div class="content">
        <img src="https://cdn-icons-png.flaticon.com/512/6598/6598519.png" alt="No Orders">
        <h3>No Orders</h3>
        <p>You haven't placed any order yet.</p>
    </div>
</div>

</body>
</html>
