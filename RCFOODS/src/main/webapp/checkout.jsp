<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>
<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background: linear-gradient(135deg, #a8edea, #fed6e3);
        margin: 0;
        padding: 50px;
    }
    h2 { 
        text-align: center; 
        margin-bottom: 25px;
        color: #333;
    }
    .checkout-box {
        background: white; 
        width: 420px; 
        margin: 0 auto; 
        padding: 25px; 
        border-radius: 15px;
        box-shadow: 0px 8px 18px rgba(0,0,0,0.15);
        transition: 0.3s ease;
    }
    .checkout-box:hover {
        transform: scale(1.02);
    }
    .checkout-box label {
        display: block; 
        margin: 12px 0 6px; 
        font-weight: bold;
        color: #444;
    }
    .checkout-box input, 
    .checkout-box select {
        width: 100%;
        padding: 10px;
        margin-bottom: 18px;
        border-radius: 8px;
        border: 1px solid #bbb;
        font-size: 14px;
    }
    .checkout-box input:focus,
    .checkout-box select:focus {
        border-color: #4CAF50;
        outline: none;
    }
    .checkout-box button {
        width: 100%;
        padding: 12px;
        background: #4CAF50;
        color: white;
        font-size: 16px;
        font-weight: bold;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        transition: 0.3s;
    }
    .checkout-box button:hover {
        background: #45a049;
        box-shadow: 0px 4px 10px rgba(0,0,0,0.2);
    }
</style>
</head>
<body>

<h2>Checkout</h2>
<div class="checkout-box">
    <form action="ConfirmOrderServlet" method="post">
        <label>Address</label>
        <input type="text" name="address" placeholder="Enter your address" required/>

        <label>Payment Mode</label>
        <select name="paymentMode">
    		<option value="CREDITCARD">Credit Card</option>
    		<option value="UPI">UPI</option>
    		<option value="CASH">Cash</option>
    		<option value="DEBITCARD">Debit Card</option>
		</select>


        <button type="submit">Confirm Order</button>
    </form>
</div>

</body>
</html>
