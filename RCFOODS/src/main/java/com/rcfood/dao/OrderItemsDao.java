package com.rcfood.dao;

import java.util.List;

import com.rcfood.model.OrderItems;

public interface OrderItemsDao {
 void addOrderItems(OrderItems orderItems);
 OrderItems getOrderItems(int orderItemId);
 void updateOrderItems(OrderItems orderItems);
 void deleteOrderItems(int orderItemId);
 List<OrderItems> getAll();
}
