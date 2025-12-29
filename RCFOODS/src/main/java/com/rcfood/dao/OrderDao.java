package com.rcfood.dao;

import java.util.List;

import com.rcfood.model.Orders;



public interface OrderDao {
int addOrder(Orders orders);
Orders getOrder(int orderId);
void updateOrder(Orders orders);
void deleteOrder(int orderId);
List<Orders> getAll();
}
