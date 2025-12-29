package com.rcfood.dao;

import java.util.List;

import com.rcfood.model.Menu;

public interface MenuDao {
void addMenu(Menu menu);
Menu getMenu(int menuId);
void updateMenu(Menu menu);
void deleteMenu(int menuId);
List<Menu> getAll();
List<Menu> getMenusByRestaurantId(int restaurantId);
}
