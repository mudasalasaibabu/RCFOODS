package com.rcfood.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.rcfood.credentials.MyCredentials;
import com.rcfood.dao.OrderItemsDao;
import com.rcfood.model.OrderItems;

public class OrderItemsDaoImplement implements OrderItemsDao{
	private Connection con;

	public static String insertQuery() {
		final String INSERT_QUERY="insert into OrderItems(orderId, menuId, name, quantity,ratings, price) values(?,?,?,?,?,?)";
		return INSERT_QUERY;
	}
	
	public static String selectQuery() {
		final String SELECT_QUERY="select * from OrderItems where orderItemId = ?";
		return SELECT_QUERY;
	}
	
	public static String updateQuery() {
		final String UPDATE_QUERY="update  OrderItems set menuId = ?, name = ?, quantity = ?, ratings = ?, price = ? where orderItemId = ?";
		return UPDATE_QUERY;
	}
	
	public static String deleteQuery() {
		final String DELETE_QUERY="delete from OrderItems where orderItemId = ?";
		return DELETE_QUERY;
	}
	
	public static String selectAll() {
		final String SELECT_ALL_QUERY="select * from OrderItems";
		return SELECT_ALL_QUERY;
	}
	
	public OrderItemsDaoImplement() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(MyCredentials.url,MyCredentials.userName,MyCredentials.password);
	    	} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
	    	}
	}


	@Override
	public void addOrderItems(OrderItems orderItems) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(OrderItemsDaoImplement.insertQuery());
			pstat.setInt(1, orderItems.getOrderId());
			pstat.setInt(2, orderItems.getMenuId());
			pstat.setString(3, orderItems.getName());
			pstat.setInt(4, orderItems.getQuantity());
			pstat.setFloat(5, orderItems.getRatings());
			pstat.setFloat(6, orderItems.getPrice());

			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public OrderItems getOrderItems(int orderItemId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		OrderItems orderItems =null;
		try {
			pstat=con.prepareStatement(OrderItemsDaoImplement.selectQuery());
			pstat.setInt(1, orderItemId);
			rs=pstat.executeQuery();
			if(rs.next()) {
				int orderId=rs.getInt("orderId");
				int menuId=rs.getInt("menuId");
				String name=rs.getString("name");
				int quantity=rs.getInt("quantity");
				float ratings=rs.getFloat("ratings");
				float price=rs.getFloat("price");
				orderItems=new OrderItems(orderId,orderItemId, menuId, name, quantity,ratings,price);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderItems;
	}

	@Override
	public void updateOrderItems(OrderItems orderItems) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(OrderItemsDaoImplement.updateQuery());
			pstat.setInt(1,orderItems.getMenuId());
			pstat.setString(2,orderItems.getName());
			pstat.setInt(3,orderItems.getQuantity());
			pstat.setFloat(4, orderItems.getRatings());
			pstat.setFloat(5, orderItems.getPrice());
			pstat.setInt(6,orderItems.getOrderItemId());
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrderItems(int orderItemId) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(OrderItemsDaoImplement.deleteQuery());
			pstat.setInt(1,orderItemId);
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<OrderItems> getAll() {
		Statement stat=null;
		ResultSet rs=null;
		OrderItems orderItems =null;
		ArrayList<OrderItems> orderItemsList=new ArrayList<OrderItems>();
		try {
			stat=con.createStatement();
			rs=stat.executeQuery(OrderItemsDaoImplement.selectAll());
			while(rs.next()) {
				int orderId=rs.getInt("orderId");
				int orderItemId=rs.getInt("orderItemId");
				int menuId=rs.getInt("menuId");
				String name=rs.getString("name");
				int quantity=rs.getInt("quantity");
				float ratings=rs.getFloat("ratings");
				float price=rs.getFloat("price");
				orderItems=new OrderItems(orderId,orderItemId, menuId, name, quantity, ratings, price);
				orderItemsList.add(orderItems);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderItemsList;
	}

}
