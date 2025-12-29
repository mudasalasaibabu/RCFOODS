<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.rcfood.model.Orders, com.rcfood.model.OrderItems" %>
<%
    List<Orders> userOrders = (List<Orders>) request.getAttribute("userOrders");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Order History</title>
<style>
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: linear-gradient(rgba(0,0,0,0.05), rgba(0,0,0,0.05)), #fff;
    margin: 0;
    padding: 20px;
    color: #333;
}

h1 {
    text-align: center;
    color: #FF6F3C;
    margin-bottom: 30px;
    font-size: 32px;
}

.order-card {
    background: #fff;
    border-radius: 20px;
    padding: 25px;
    margin-bottom: 30px;
    width: 80%;
    max-width: 800px;
    margin-left: auto;
    margin-right: auto;
    box-shadow: 0 12px 30px rgba(0,0,0,0.1);
    transition: transform 0.3s, box-shadow 0.3s;
}
.order-card:hover {
    transform: translateY(-5px);
    box-shadow: 0 20px 35px rgba(0,0,0,0.15);
}

.order-header {
    font-size: 22px;
    font-weight: bold;
    color: #FF6F3C;
    margin-bottom: 15px;
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 10px;
}

th, td {
    padding: 10px;
    text-align: left;
}

th {
    background-color: #FF6F3C;
    color: white;
}

td {
    background-color: #fff4e6;
}

.total-row td {
    font-weight: bold;
    background: linear-gradient(to right, #FF6F3C, #FF8F50);
    color: white;
}

.back-btn {
    display: block;
    width: 200px;
    margin: 20px auto;
    text-align: center;
    padding: 12px 0;
    background: linear-gradient(to right, #FF6F3C, #FF8F50);
    color: white;
    text-decoration: none;
    border-radius: 15px;
    font-size: 18px;
    transition: transform 0.2s, box-shadow 0.2s;
}
.back-btn:hover {
    transform: translateY(-3px);
    box-shadow: 0 10px 20px rgba(0,0,0,0.3);
}
</style>
</head>
<body>

<h1>Your Order History</h1>

<% if (userOrders != null && !userOrders.isEmpty()) { %>
    <% for (Orders order : userOrders) { %>
        <div class="order-card">
            <div class="order-header">
                Order ID: <%= order.getOrderId() %> | 
                Total: ₹<%= order.getTotalAmount() %> | 
                Status: <%= order.getStatus() %>
            </div>
            <table>
                <tr>
                    <th>Item Name</th>
                    <th>Quantity</th>
                    <th>Price (each)</th>
                    <th>Total</th>
                </tr>
                <%
                    List<OrderItems> items = order.getOrderItemsList();
                    double orderTotal = 0;
                    if(items != null && !items.isEmpty()) {
                        for(OrderItems item : items) {
                            double itemTotal = item.getPrice() * item.getQuantity();
                            orderTotal += itemTotal;
                %>
                <tr>
                    <td><%= item.getName() %></td>
                    <td><%= item.getQuantity() %></td>
                    <td>₹<%= item.getPrice() %></td>
                    <td>₹<%= itemTotal %></td>
                </tr>
                <%      }
                    } else { %>
                <tr>
                    <td colspan="4">No items found for this order.</td>
                </tr>
                <% } %>
                <tr class="total-row">
                    <td colspan="3">Grand Total</td>
                    <td>₹<%= orderTotal %></td>
                </tr>
            </table>
        </div>
    <% } %>
<% } else { %>
    <p style="text-align:center; font-size:20px; color:#FF6F3C;">You have no orders yet.</p>
<% } %>

<a href="Restaurant.jsp" class="back-btn">Back to Restaurants</a>

</body>
</html>
