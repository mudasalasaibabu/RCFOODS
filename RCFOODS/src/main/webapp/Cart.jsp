<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection,com.rcfood.model.CartCreator, com.rcfood.model.CartItems" %>
<%
    CartCreator cart = (CartCreator) session.getAttribute("cart");
    if (cart == null) {
        cart = new CartCreator();
        session.setAttribute("cart", cart);
    }
    Collection<CartItems> items = cart.getAllItems();
    float grandTotal = 0;
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>
<style>
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    margin: 0;
    padding: 20px;
    /* Background image + dark overlay */
    background: linear-gradient(rgba(0,0,0,0.4), rgba(0,0,0,0.4)), 
                url('https://images.unsplash.com/photo-1600891964599-f61ba0e24092?auto=format&fit=crop&w=1350&q=80') no-repeat center center fixed;
    background-size: cover;
    color: #fff;
}

h2 {
    text-align: center;
    color: #ffeb3b;
    margin-bottom: 30px;
    text-shadow: 2px 2px 5px rgba(0,0,0,0.5);
}

.cart-container {
    display: flex;
    flex-direction: column;
    align-items: center;
}

.cart-card {
    background: rgba(255,255,255,0.95); /* semi-transparent white */
    color: #333;
    width: 600px; /* increased width */
    margin: 20px 0;
    padding: 25px;
    border-radius: 20px;
    box-shadow: 0 12px 30px rgba(0,0,0,0.4);
    transition: transform 0.3s, box-shadow 0.3s;
}
.cart-card:hover {
    transform: translateY(-7px);
    box-shadow: 0 20px 35px rgba(0,0,0,0.5);
}

.item-top {
    display: flex;
    align-items: center;
    gap: 25px;
}

.item-top img {
    width: 110px; /* bigger image */
    height: 110px;
    object-fit: cover;
    border-radius: 15px;
    border: 3px solid #FF6F3C;
    box-shadow: 0 4px 10px rgba(0,0,0,0.2);
}

.item-header {
    font-size: 22px;
    font-weight: bold;
    color: #FF6F3C;
}

.item-price {
    font-size: 18px;
    color: #FF5722;
    margin-top: 5px;
}

.quantity-box {
    display: flex;
    align-items: center;
    margin: 20px 0;
}

.quantity-box input {
    width: 55px;
    text-align: center;
    margin: 0 10px;
    padding: 8px;
    font-size: 16px;
    border-radius: 8px;
    border: 1px solid #ccc;
}

.btn {
    padding: 8px 14px;
    border: none;
    border-radius: 10px;
    cursor: pointer;
    margin: 3px;
    font-size: 16px;
    transition: all 0.3s;
}

.plus {
    background: #4caf50;
    color: white;
}
.plus:hover { background: #43a047; }

.minus {
    background: #f44336;
    color: white;
}
.minus:hover { background: #e53935; }

.delete {
    background: #ff9800;
    color: white;
}
.delete:hover { background: #fb8c00; }

.grand-total {
    margin-top: 40px;
    font-size: 26px;
    font-weight: bold;
    text-align: center;
    color: #ffffff;
    padding: 15px 0;
    background: linear-gradient(to right, #FF6F3C, #FF8F50);
    border-radius: 15px;
    width: 350px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.4);
}

.add-more {
    margin-top: 30px;
    text-align: center;
}

.add-more a {
    padding: 14px 30px;
    background: linear-gradient(to right, #ff6f3c, #ff8f50);
    color: white;
    text-decoration: none;
    border-radius: 12px;
    font-size: 18px;
    transition: transform 0.2s, box-shadow 0.2s;
}
.add-more a:hover {
    transform: translateY(-3px);
    box-shadow: 0 8px 15px rgba(0,0,0,0.3);
}

.checkout-btn {
    margin-top: 25px;
    text-align: center;
}

.checkout-btn button {
    padding: 14px 35px;
    background: linear-gradient(to right, #FF6F3C, #FF8F50);
    color: white;
    border: none;
    border-radius: 15px;
    font-size: 18px;
    cursor: pointer;
    transition: transform 0.3s, box-shadow 0.3s;
}

.checkout-btn button:hover {
    transform: translateY(-4px);
    box-shadow: 0 10px 20px rgba(0,0,0,0.4);
}
</style>
</head>
<body>

<h2>Your Cart</h2>

<div class="cart-container">
<% if (items.isEmpty()) { %>
    <p style="font-size:20px; color:#ffeb3b;">Your cart is empty.</p>
<% } else {
    for (CartItems ci : items) {
        float total = ci.getPrice() * ci.getQuantity();
        grandTotal += total;
%>
    <div class="cart-card">
        <div class="item-top">
            <img src="<%= request.getContextPath() + "/" + ci.getImagePath() %>" alt="<%= ci.getItemName() %>">
            <div>
                <div class="item-header"><%= ci.getItemName() %></div>
                <div class="item-price">Price: ₹<%= ci.getPrice() %></div>
            </div>
        </div>

        <div class="quantity-box">
            <form action="CartServlet" method="post" style="display:inline;">
                <input type="hidden" name="itemId" value="<%= ci.getMenuId() %>"/>
                <input type="hidden" name="action" value="decrease"/>
                <button type="submit" class="btn minus">-</button>
            </form>
            <input type="text" value="<%= ci.getQuantity() %>" readonly/>
            <form action="CartServlet" method="post" style="display:inline;">
                <input type="hidden" name="itemId" value="<%= ci.getMenuId() %>"/>
                <input type="hidden" name="action" value="increase"/>
                <button type="submit" class="btn plus">+</button>
            </form>
        </div>

        <div>
            <form action="CartServlet" method="post" style="display:inline;">
                <input type="hidden" name="itemId" value="<%= ci.getMenuId() %>"/>
                <input type="hidden" name="action" value="delete"/>
                <button type="submit" class="btn delete">Remove</button>
            </form>
            <span style="margin-left:12px; font-weight:bold; font-size:17px;">Total: ₹<%= total %></span>
        </div>
    </div>
<% } %>

<div class="grand-total">Grand Total: ₹<%= grandTotal %></div>
<% } %>
</div>

<div class="add-more">
    <a href="Menu.jsp">ADD MORE ITEMS</a>
</div>

<div class="checkout-btn">
    <form action="checkout.jsp" method="get">
        <button type="submit">
            Proceed to Checkout
        </button>
    </form>
</div>

</body>
</html>
