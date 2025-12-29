package com.rcfood.model;

import java.util.List;

public class Orders {
private int orderId;
private int restaurantId;
private int userId;
private Float totalAmount;
private ModeOfPayment modeOfPayment;
private Status status;
private List<OrderItems> orderItemsList;

public List<OrderItems> getOrderItemsList() {
    return orderItemsList;
}

public void setOrderItemsList(List<OrderItems> orderItemsList) {
    this.orderItemsList = orderItemsList;
}

public Orders() {
	super();
}
public Orders(int orderId, int restaurantId, int userId, Float totalAmount, ModeOfPayment modeOfPayment,
		Status status) {
	super();
	this.orderId = orderId;
	this.restaurantId = restaurantId;
	this.userId = userId;
	this.totalAmount = totalAmount;
	this.modeOfPayment = modeOfPayment;
	this.status = status;
}
public int getOrderId() {
	return orderId;
}
public void setOrderId(int orderId) {
	this.orderId = orderId;
}
public int getRestaurantId() {
	return restaurantId;
}
public void setRestaurantId(int restaurantId) {
	this.restaurantId = restaurantId;
}
public int getUserId() {
	return userId;
}
public void setUserId(int userId) {
	this.userId = userId;
}
public Float getTotalAmount() {
	return totalAmount;
}
public void setTotalAmount(Float totalAmount) {
	this.totalAmount = totalAmount;
}
public ModeOfPayment getModeOfPayment() {
	return modeOfPayment;
}
public void setModeOfPayment(ModeOfPayment modeOfPayment) {
	this.modeOfPayment = modeOfPayment;
}
public Status getStatus() {
	return status;
}
public void setStatus(Status status) {
	this.status = status;
}

}
