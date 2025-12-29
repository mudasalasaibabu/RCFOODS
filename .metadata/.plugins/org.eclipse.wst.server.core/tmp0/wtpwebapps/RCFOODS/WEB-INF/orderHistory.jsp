<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.rcfood.daoimpl.OrderDaoImplement, com.rcfood.daoimpl.OrderItemsDaoImplement, com.rcfood.daoimpl.OrderHistoryDaoImplement, com.rcfood.model.Orders, com.rcfood.model.OrderHistory, com.rcfood.model.OrderItems" %>
<%
    int userId = (int) session.getAttribute("userId"); // get userId from session

    OrderHistoryDaoImplement orderHistoryDao = new OrderHistoryDaoImplement();
    OrderDaoImplement orderDao = new OrderDaoImplement();
    OrderItemsDaoImplement orderItemsDao = new OrderItemsDaoImplement();

    List<OrderHistory> historyList = orderHistoryDao.getAll();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order History</title>
    <style>
        table {
            width: 80%;
            border-collapse: collapse;
            margin: 20px auto;
        }
        th, td {
            border: 1px solid gray;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }
        h2 {
            text-align: center;
        }
    </style>
</head>
<body>
    <h2>Order History</h2>
    <table>
        <tr>
            <th>Order ID</th>
            <th>Items</th>
            <th>Total Amount</th>
            <th>Status</th>
        </tr>
        <%
            for(OrderHistory history : historyList) {
                if(history.getUserId() != userId) continue; // show only current user's orders
                Orders order = orderDao.getOrder(history.getOrderId());
                List<OrderItems> items = orderItemsDao.getAll();
        %>
        <tr>
            <td><%= order.getOrderId() %></td>
            <td>
                <%
                    for(OrderItems item : items) {
                        if(item.getOrderId() == order.getOrderId()) {
                %>
                    <%= item.getName() %> (Qty: <%= item.getQuantity() %>)<br/>
                <%
                        }
                    }
                %>
            </td>
            <td><%= order.getTotalAmount() %></td>
            <td><%= order.getStatus().name() %></td>
        </tr>
        <%
            }
        %>
    </table>
</body>
</html>
