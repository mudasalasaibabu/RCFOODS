package com.rcfood.model;

public class OrderItems {
	private int orderId;
private int orderItemId;
private int menuId;
private String name;
private int quantity;
private float ratings;
private float price;
public OrderItems() {
	super();
}
public OrderItems(int orderId,int orderItemId, int menuId, String name, int quantity,float ratings, float price) {
	super();
	this.orderId=orderId;
	this.orderItemId = orderItemId;
	this.menuId = menuId;
	this.name = name;
	this.quantity = quantity;
	this.ratings= ratings;
	this.price = price;
}
public int getOrderId() {
	return orderId;
}
public void setOrderId(int orderId) {
	this.orderId = orderId;
}
public int getOrderItemId() {
	return orderItemId;
}
public void setOrderItemId(int orderItemId) {
	this.orderItemId = orderItemId;
}
public int getMenuId() {
	return menuId;
}
public void setMenuId(int menuId) {
	this.menuId = menuId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public float getRatings() {
	return ratings;
}
public void setRatings(float ratings) {
	this.ratings = ratings;
}
public float getPrice() {
	return price;
}
public void setPrice(float price) {
	this.price = price;
}
}
