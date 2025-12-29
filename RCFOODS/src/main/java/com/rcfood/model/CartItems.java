package com.rcfood.model;

public class CartItems {
private int menuId;
private int restId;
private String itemName;
private float price;
private int quantity;
private String imagePath;
public CartItems() {
	super();
}
public CartItems(int menuId, String itemName, float price, int quantity, String imagePath) {
	super();
	this.menuId = menuId;
	this.itemName = itemName;
	this.price = price;
	this.quantity = quantity;
	this.imagePath = imagePath;
}
public int getMenuId() {
	return menuId;
}
public void setMenuId(int menuId) {
	this.menuId = menuId;
}
public int getRestId() {
	return restId;
}
public void setRestId(int restId) {
	this.restId = restId;
}
public String getItemName() {
	return itemName;
}
public void setItemName(String itemName) {
	this.itemName = itemName;
}
public float getPrice() {
	return price;
}
public void setPrice(float price) {
	this.price = price;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public String getImagePath() {
	return imagePath;
}
public void setImagePath(String imagePath) {
	this.imagePath = imagePath;
} 

}
