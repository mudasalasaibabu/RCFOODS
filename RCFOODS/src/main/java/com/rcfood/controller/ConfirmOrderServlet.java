package com.rcfood.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rcfood.daoimpl.OrderDaoImplement;
import com.rcfood.daoimpl.OrderHistoryDaoImplement;
import com.rcfood.daoimpl.OrderItemsDaoImplement;
import com.rcfood.model.CartCreator;
import com.rcfood.model.CartItems;
import com.rcfood.model.ModeOfPayment;
import com.rcfood.model.OrderHistory;
import com.rcfood.model.OrderItems;
import com.rcfood.model.Orders;
import com.rcfood.model.Status;
import com.rcfood.model.User;

@WebServlet("/ConfirmOrderServlet")
public class ConfirmOrderServlet extends HttpServlet {
    private OrderDaoImplement orderDao = new OrderDaoImplement();
    private OrderItemsDaoImplement orderItemsDao = new OrderItemsDaoImplement();
    private OrderHistoryDaoImplement orderHistoryDao = new OrderHistoryDaoImplement();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("CurrentUser");
        if (currentUser == null) {
            response.sendRedirect("SignIn.jsp");
            return;
        }
        int userId = currentUser.getUserId();

        CartCreator cart = (CartCreator) session.getAttribute("cart");
        if (cart == null || cart.getAllItems().isEmpty()) {
            response.sendRedirect("Cart.jsp");
            return;
        }

        int restaurantId = cart.getAllItems().iterator().next().getRestId();

        // Calculate total amount
        float totalAmount = 0;
        for (CartItems item : cart.getAllItems()) {
            totalAmount += item.getPrice() * item.getQuantity();
        }

        // Create order and get generated orderId
        Orders order = new Orders(0, restaurantId, userId, totalAmount,
                ModeOfPayment.valueOf(request.getParameter("paymentMode")), Status.CONFIRMED);
        int orderId = orderDao.addOrder(order);

        // Insert each cart item
        for (CartItems item : cart.getAllItems()) {
            OrderItems orderItem = new OrderItems();
            orderItem.setOrderId(orderId);
            orderItem.setMenuId(item.getMenuId());
            orderItem.setName(item.getItemName());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getPrice());
            orderItemsDao.addOrderItems(orderItem);
        }

        // Insert into order history
        orderHistoryDao.addOrderHistory(new OrderHistory(0, orderId, userId));

        // Pass cart to thank you page
        request.setAttribute("cart", cart);

        // Clear cart
        session.removeAttribute("cart");

        // Forward to Thank You page
        request.getRequestDispatcher("ConformationOrder.jsp").forward(request, response);
    }
}
