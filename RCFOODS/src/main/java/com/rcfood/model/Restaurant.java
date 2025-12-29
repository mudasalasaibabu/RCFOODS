package com.rcfood.model;

public class Restaurant {
private int restaurantId;
private String name;
private String imagePath;
private Float ratings;
private int eta;
private String cuisineType;
private String address;
private boolean isActive;
private int restaurantOwnerId;
public int getRestaurantId() {
	return restaurantId;
}
public void setRestaurantId(int restaurantId) {
	this.restaurantId = restaurantId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getImagePath() {
	return imagePath;
}
public void setImagePath(String imagePath) {
	this.imagePath = imagePath;
}
public Float getRatings() {
	return ratings;
}
public void setRatings(Float ratings) {
	this.ratings = ratings;
}
public int getEta() {
	return eta;
}
public void setEta(int eta) {
	this.eta = eta;
}
public String getCuisineType() {
	return cuisineType;
}
public void setCuisineType(String cuisineType) {
	this.cuisineType = cuisineType;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public boolean isActive() {
	return isActive;
}
public void setActive(boolean isActive) {
	this.isActive = isActive;
}
public int getRestaurantOwnerId() {
	return restaurantOwnerId;
}
public void setRestaurantOwnerId(int restaurantOwnerId) {
	this.restaurantOwnerId = restaurantOwnerId;
}
public Restaurant(int restaurantId, String name, String imagePath, Float ratings, int eta, String cuisineType,
		String address, boolean isActive, int restaurantOwnerId) {
	super();
	this.restaurantId = restaurantId;
	this.name = name;
	this.imagePath = imagePath;
	this.ratings = ratings;
	this.eta = eta;
	this.cuisineType = cuisineType;
	this.address = address;
	this.isActive = isActive;
	this.restaurantOwnerId = restaurantOwnerId;
}
public Restaurant() {
	super();
}

}