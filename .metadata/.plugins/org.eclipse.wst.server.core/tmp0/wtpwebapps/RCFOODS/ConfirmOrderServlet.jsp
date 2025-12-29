<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection, com.rcfood.model.CartItems, com.rcfood.model.CartCreator" %>
<%
    CartCreator cart = (CartCreator) request.getAttribute("cart");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Confirmation</title>
    <style>
        body { 
            font-family: 'Segoe UI', sans-serif; 
            background: #f4f9f4;
            margin: 0;
            padding: 40px;
        }
        .receipt {
            border: 2px dashed #4CAF50;
            width: 450px;
            margin: auto;
            padding: 25px;
            border-radius: 12px;
            background: white;
            box-shadow: 0px 6px 14px rgba(0,0,0,0.1);
        }
        h2 {
            color: #2e7d32;
            margin-bottom: 5px;
        }
        p {
            margin: 5px 0 20px;
            font-size: 15px;
            color: #555;
        }
        table {
            width: 100%;
            margin-top: 10px;
            border-collapse: collapse;
        }
        td, th {
            padding: 10px;
            text-align: left;
            font-size: 14px;
        }
        th {
            border-bottom: 2px solid #ddd;
            color: #333;
        }
        tr:nth-child(even) {
            background: #f9f9f9;
        }
        .total {
            border-top: 2px solid #333;
            font-weight: bold;
            font-size: 16px;
        }
        .thanks {
            margin-top: 20px;
            color: #388e3c;
            font-size: 15px;
        }
    </style>
</head>
<body>
    <div class="receipt">
        <h2>Order Confirmation</h2>
        <p>Thank you for shopping with us!</p>
        <table>
            <tr>
                <th>Item</th>
                <th>Cost/Price</th>
            </tr>
            <%
                double total = 0;
                for (CartItems item : cart.getAllItems()) {
                    total += item.getPrice() * item.getQuantity();
            %>
            <tr>
                <td><%= item.getItemName() %> (x<%= item.getQuantity() %>)</td>
                <td>₹<%= item.getPrice() * item.getQuantity() %></td>
            </tr>
            <% } %>
            <tr class="total">
                <td>Total</td>
                <td>₹<%= total %></td>
            </tr>
        </table>
        <p class="thanks">Your order will be delivered soon 🚚</p>
    </div>
</body>
</html>
