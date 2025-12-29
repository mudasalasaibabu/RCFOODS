<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.rcfood.model.Restaurant,com.rcfood.model.User" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant List</title>
<style>
@import url('https://fonts.googleapis.com/css2?family=Bungee+Spice&display=swap');

html, body {
    height: 100%;
    margin: 0;
    padding: 0;
    font-family: Arial, sans-serif;
    /*background-color: #FFF5E6; */
    background-color: #fff;
}

.header {
    display: flex;
    flex-direction: row;
    justify-content: space-between;
    align-items: center; 
    box-shadow: 0 4px 10px rgba(0,0,0,0.2);
    padding: 10px 30px;
    background-color: #FF6F3C; /* header color */
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    z-index: 1000; 
    height: 80px; 
    color: #fff;
}

.LogoSection {
    display: flex;
    gap: 15px;
    align-items: center; 
    justify-content: center;
}

.Logoname {
    font-size: 22px;
    font-weight: bold;
    color: #fff;
}

.MenuSection ul {
    display: flex;
    gap: 30px;
    list-style-type: none;
    margin: 0;
    padding: 0;
    padding-right:120px;
}

li {
    cursor: pointer;
    font-size: 18px;
    font-weight: bold;
}

.MenuSection ul li a {
    text-decoration: none;
    color: #fff; /* header links */
    font-weight: bold;
}

.MenuSection ul li:hover,.MenuSection ul li:hover a {
    color: black; /* lighter orange on hover */
}

.Content {
    padding-top: 180px;
    display: flex;
    flex-wrap: wrap;
    gap: 65px; 
    justify-content: center;
    padding-left: 50px;
    padding-right: 50px;
    box-sizing: border-box;
    background-color: #FFF5E6; /* body background */
}

.restaurant {
    flex: 0 0 16%; 
    border-radius: 10px;
    display: flex;
    flex-direction: column;
    align-items: center;
    box-shadow: 0 0 0 black;
   background-color:transparent; /* card background */
    padding: 15px;
    transition: transform 0.2s ease, box-shadow 0.2s ease;
    cursor: pointer;
}

.restaurant:hover {
    transform: scale(1.03); 
    box-shadow: 0 0 0 black;
}

.restaurant img {
    width: 100%;
    aspect-ratio: 1 / 1; 
    object-fit: cover;
    margin-bottom: 12px;
    border-radius: 20px;
}

.restaurant-details {
    text-align: center;
    font-size: 14px;
    color: #2C2C2C;
}

.restaurant-details strong {
    font-size: 26px;
    display: block;
    margin-bottom: 5px;
}

h1{
    font-family: "Bungee Spice", sans-serif;
    color: #FF6F3C;
}
</style>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>

<%
    User currentUser = (User) session.getAttribute("CurrentUser");
%>

<div class="header">
    <div class="LogoSection">
        <img src="RCFoodsImages/Logo.png.png" alt="Paradise Biryani" width="80" height="70">
        <span class="Logoname">MyLogo</span>
    </div>

    <div class="MenuSection">
        <ul>
            <li>About Us</li>
            <li>
                <%
                    if(currentUser != null) {
                %>
                    <a href="Profile.jsp"><i class="fas fa-user"></i> <%= currentUser.getUserName() %></a>
                <%
                    } else {
                %>
                    <a href="SignIn.jsp"><i class="fas fa-user"></i> Sign In</a>
                <%
                    }
                %>
            </li>
            <li><a href="Cart.jsp">Cart</a></li>
             <%
        	if(currentUser != null) {
   			 %>
        		<li><a href="OrderHistoryServlet">Order History</a></li>
    		<%
       			 }
   			 %>
        </ul>
    </div>
</div>

<div class="Content">

<%
    if(currentUser != null) {
%>
    <h1 style="width:100%; text-align:center; margin-bottom:20px;">
        Welcome, <%= currentUser.getUserName() %>
    </h1>
<%
    }
%>

<%
    List<Restaurant> rl = (List<Restaurant>) session.getAttribute("restaurantList");
    if (rl != null && !rl.isEmpty()) {
        for (Restaurant restaurant : rl) {
%>

    <div class="restaurant" 
         onclick="window.location='MenuServlet?restaurantId=<%= restaurant.getRestaurantId() %>';">
        <img src='<%= request.getContextPath() + "/" + restaurant.getImagePath() %>' alt='<%= restaurant.getName() %>'>
        <div class="restaurant-details">
            <strong><%= restaurant.getName() %></strong>
            <span style="display: flex; align-items: center; gap: 5px; font-size: 15px; color: #333;">
                <span style="color: gold; font-size: 25px; line-height: 1">★</span>
                <span style="font-size: 18px;"><%= restaurant.getRatings() %></span>
                <span style="font-size: 20px; font-weight:bold;">• <%= restaurant.getEta() %> mins</span>
            </span>
            <span style="font-size: 17px; color: #555; line-height: 1.2; margin-top: 2px;">
                <%= restaurant.getCuisineType() %>
            </span>
        </div>
    </div>

<%
        }
    } else {
%>
    <p>No restaurants available.</p>
<%
    }
%>
</div>

</body>
</html>
