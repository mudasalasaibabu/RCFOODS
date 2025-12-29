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
        body { font-family: Arial, sans-serif; text-align: center; background: #f7f7f7; }
        .receipt {
            border: 2px solid #90ee90;
            width: 400px;
            margin: 50px auto;
            padding: 20px;
            background: #f9fff9;
            border-radius: 10px;
        }
        table {
            width: 100%;
            margin-top: 10px;
            border-collapse: collapse;
        }
        td, th {
            padding: 8px;
            text-align: left;
        }
        th {
            border-bottom: 1px solid black;
        }
        .total {
            border-top: 2px solid black;
            font-weight: bold;
        }
        .btn {
            display: inline-block;
            padding: 12px 25px;
            margin-top: 20px;
            font-size: 16px;
            background: #FF6F3C;
            color: white;
            border: none;
            border-radius: 10px;
            text-decoration: none;
            cursor: pointer;
            transition: all 0.3s;
        }
        .btn:hover {
            background: #ff8f50;
        }
    </style>
</head>
<body>
    <div class="receipt">
        <h2>Order Confirmation</h2>
        <p>Thank you for your order!</p>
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
        <a href="OrderHistoryServlet" class="btn">View Order History</a>
    </div>
</body>
</html>
