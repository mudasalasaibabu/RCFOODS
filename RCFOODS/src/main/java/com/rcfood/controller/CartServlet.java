package com.rcfood.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.rcfood.model.CartCreator;
import com.rcfood.model.CartItems;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        CartCreator cart = (CartCreator) session.getAttribute("cart");
        if (cart == null) {
            cart = new CartCreator();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");
        String itemIdStr = req.getParameter("itemId");
        if (action == null || itemIdStr == null) {
            resp.sendRedirect("Cart.jsp");
            return;
        }

        if ("add".equals(action)) {
            int itemId = Integer.parseInt(req.getParameter("itemId"));
            String itemName = req.getParameter("itemName");
            float price = Float.parseFloat(req.getParameter("price"));
            String imagePath = req.getParameter("imagePath");
            int quantity = 1;
            String qtyStr = req.getParameter("quantity");
            if (qtyStr != null) {
                quantity = Integer.parseInt(qtyStr);
            }

            // Get restaurantId from hidden input in Menu.jsp
            int restId = Integer.parseInt(req.getParameter("restaurantId"));

            boolean found = false;
            for (CartItems ci : cart.getAllItems()) {
                if (ci.getMenuId() == itemId) {
                    ci.setQuantity(ci.getQuantity() + quantity);
                    found = true;
                    break;
                }
            }
            if (!found) {
                CartItems newItem = new CartItems(itemId, itemName, price, quantity, imagePath);
                newItem.setRestId(restId); // store restaurantId
                cart.addCartItem(newItem);
            }

            resp.sendRedirect("Cart.jsp");
            return;
        } else {
            int itemId = Integer.parseInt(itemIdStr);
            switch (action) {
                case "increase":
                    for (CartItems ci : cart.getAllItems()) {
                        if (ci.getMenuId() == itemId) {
                            ci.setQuantity(ci.getQuantity() + 1);
                            break;
                        }
                    }
                    break;
                case "decrease":
                    for (CartItems ci : cart.getAllItems()) {
                        if (ci.getMenuId() == itemId) {
                            int qty = ci.getQuantity() - 1;
                            if (qty <= 0) {
                                cart.deleteCartItem(itemId);
                            } else {
                                ci.setQuantity(qty);
                            }
                            break;
                        }
                    }
                    break;
                case "delete":
                    cart.deleteCartItem(itemId);
                    break;
                default:
                    break;
            }
            resp.sendRedirect("Cart.jsp");
        }
    }
}
