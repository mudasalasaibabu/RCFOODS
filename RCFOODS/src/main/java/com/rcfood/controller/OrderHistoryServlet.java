package com.rcfood.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rcfood.daoimpl.OrderDaoImplement;
import com.rcfood.daoimpl.OrderItemsDaoImplement;
import com.rcfood.model.OrderItems;
import com.rcfood.model.Orders;
import com.rcfood.model.User;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {
    private OrderDaoImplement orderDao = new OrderDaoImplement();
    private OrderItemsDaoImplement orderItemsDao = new OrderItemsDaoImplement();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("CurrentUser");
        if (currentUser == null) {
            response.sendRedirect("SignIn.jsp");
            return;
        }
        int userId = currentUser.getUserId();


        // 1️⃣ Fetch all orders of this user
        List<Orders> allOrders = orderDao.getAll();
        List<Orders> userOrders = new ArrayList<>();
        for (Orders o : allOrders) {
            if (o.getUserId() == userId) {
                userOrders.add(o);
            }
        }

        // 2️⃣ Fetch all items for each order
        List<OrderItems> allItems = orderItemsDao.getAll();
        for (Orders order : userOrders) {
            List<OrderItems> orderItemsList = new ArrayList<>();
            for (OrderItems item : allItems) {
                if (item.getOrderId() == order.getOrderId()) {
                    orderItemsList.add(item);
                }
            }
            // Store items as a request attribute for each order (you can use map or just separate list)
            order.setOrderItemsList(orderItemsList); // make sure you add this method in Orders model
        }

        // 3️⃣ Set in request and forward to JSP
        request.setAttribute("userOrders", userOrders);
        request.getRequestDispatcher("orderHistory.jsp").forward(request, response);
    }
}
