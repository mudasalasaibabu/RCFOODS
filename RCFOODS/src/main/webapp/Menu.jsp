<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.rcfood.model.Menu,com.rcfood.model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Menu</title>
<style>
@import url('https://fonts.googleapis.com/css2?family=Bungee+Spice&display=swap');
body {
  margin: 0;
  padding: 0;
  display: flex;
  flex-direction: column;
  align-items: center;
  font-family: Arial, sans-serif;
  background-color: rgb(226, 180, 163);
}

/* Menu styles */
.menu-item {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  width: 96%;
  padding: 20px 0;
  border-bottom: 1px solid #ddd;
  margin-top: 30px;
  box-shadow: 0 2px 6px lightgrey;
  background-color: rgb(242, 141, 105);
  border-radius:30px;
}

.menu-text {
  flex: 1;
  padding-right: 480px;         
  min-width: 200px;
  max-width: calc(100% - 180px);
}

.menu-text h3 {
  font-size: 23px;
  font-weight: bold;
  white-space: normal;         
  word-wrap: break-word;       
  margin: 0 0 5px 0;
}

.menu-text p {
  margin: 5px 0;
  color: #555;
  font-size: 14px;
}

.price {
  font-size: 19px;
  font-weight: bold;
  margin: 10px 0;
}

.rating {
  color: green;
  font-size: 18px;
  margin: 4px 0;
}

.menu-image {
  position: relative;
  text-align: center;
  width: 160px;     
  flex-shrink: 0;
}

.menu-image img {
  height: 120px;
  width: 140px;
  object-fit: cover;
  border-radius: 10px;
}

.add-btn {
  background: white;
  border: 1px solid #28a745;
  color: #28a745;
  font-weight: bold;
  font-size: 14px;
  padding: 4px 12px;
  border-radius: 6px;
  cursor: pointer;
  margin-top: 5px;
}

.add-btn:hover {
  background: #28a745;
  color: white;
}

.qty-container {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 5px;
  margin-bottom: 6px;
}

.qty-btn {
  width: 28px;
  height: 28px;
  border: 1px solid #ccc;
  background: white;
  border-radius: 4px;
  cursor: pointer;
  font-weight: bold;
  font-size: 16px;
}

.qty-input {
  width: 40px;
  text-align: center;
  border-radius: 6px;
  border: 1px solid #ccc;
  padding: 4px;
}

.restaurant-header {
  font-weight:bold;
  border:1px solid lightgrey;
  width:750px;
  margin-right:100px;
  box-shadow: 0 2px 6px lightgrey;
  height:150px;
}

.rat,.min,.type{
  padding-top:5px;
  padding-left:50%;
  vertical-align:center;
}

h2{
 font-family: "Bungee Spice", sans-serif;
}
</style>
<script>
function increaseQty(id){
    let qtyInput = document.getElementById("qty-"+id);
    qtyInput.value = parseInt(qtyInput.value) + 1;
}
function decreaseQty(id){
    let qtyInput = document.getElementById("qty-"+id);
    let current = parseInt(qtyInput.value);
    if(current > 1){
        qtyInput.value = current - 1;
    }
}
</script>
</head>
<body>
<%
Restaurant currentRes = (Restaurant) session.getAttribute("currentRestaurant");
if(currentRes != null){
%>
<div> <h2><%= currentRes.getName() %></h2></div>
<div class="restaurant-header">
    <span class="rat" style="display: flex; align-items: center; gap: 10px; font-size: 15px; color: #333;">
    <span style="color: gold; font-size: 25px; line-height: 1">★</span>
    <span style="font-size: 24px;"><%= currentRes.getRatings() %></span>
    </span><br>
    <span class="min" style="display: flex; align-items: center;font-size: 24px;color: #333;">• <%= currentRes.getEta() %> mins</span><br>
    <span class="type" style="display: flex; align-items: center;font-size: 25px; color: #333;">
    <span ><%= currentRes.getCuisineType() %></span>
    </span>
</div>
<%
}
%>

<div class="menu-container">
<%
List<Menu> m = (List<Menu>) session.getAttribute("menuList");
if(m != null){
    for(Menu menu : m){
%>
  <div class="menu-item">
    <div class="menu-text">
      <h3><%= menu.getName() %></h3>
      <div class="price">₹<%= menu.getPrice() %></div>
      <div class="rating">★ <%= menu.getRatings() %></div>
      <p><%= menu.getDescription() %></p>
    </div>

    <div class="menu-image">
      <img src="<%= request.getContextPath() + "/" + menu.getImagePath() %>" 
           alt="<%= menu.getName() %>">

      <!-- Quantity with + / - buttons -->
      <form action="CartServlet" method="post" style="margin-top:10px;">
        <input type="hidden" name="action" value="add">
        <input type="hidden" name="itemId" value="<%= menu.getMenuId() %>">
        <input type="hidden" name="itemName" value="<%= menu.getName() %>">
        <input type="hidden" name="price" value="<%= menu.getPrice() %>">
        <input type="hidden" name="imagePath" value="<%= menu.getImagePath() %>">
        <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">

        <div class="qty-container">
          <button type="button" class="qty-btn" onclick="decreaseQty('<%= menu.getMenuId() %>')">-</button>
          <input type="number" id="qty-<%= menu.getMenuId() %>" name="quantity" 
                 value="1" min="1" class="qty-input">
          <button type="button" class="qty-btn" onclick="increaseQty('<%= menu.getMenuId() %>')">+</button>
        </div>
        
        <button type="submit" class="add-btn">ADD</button>
      </form>
    </div>
  </div>
<%
    }
} else {
%>
  <p>No menu items available.</p>
<%
}
%>
</div>

</body>
</html>
