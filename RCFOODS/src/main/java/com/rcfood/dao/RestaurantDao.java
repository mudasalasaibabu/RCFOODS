package com.rcfood.dao;

import java.util.List;

import com.rcfood.model.Restaurant;
import com.rcfood.model.User;

public interface RestaurantDao {
void addRestaurant(Restaurant restaurant);
Restaurant getRestaurant(int restaurantId);
void updateRestaurant(Restaurant restaurant);
void deleteRestaurant(int restaurantId);
List<Restaurant> getAll();
}
