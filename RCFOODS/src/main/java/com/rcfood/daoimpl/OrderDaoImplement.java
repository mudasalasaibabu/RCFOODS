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
import com.rcfood.dao.OrderDao;
import com.rcfood.model.ModeOfPayment;
import com.rcfood.model.Orders;
import com.rcfood.model.Status;

public class OrderDaoImplement implements OrderDao{
private Connection con;
	
	public static String insertQuery() {
		final String INSERT_QUERY="insert into orders (restaurantId, userId, totalAmount, modeOfPayment, status) values(?,?,?,?,?)";
		return INSERT_QUERY;
	}
	
	public static String selectQuery() {
		final String SELECT_QUERY="select * from orders where orderId = ?";
		return SELECT_QUERY;
	}
	
	public static String updateQuery() {
		final String UPDATE_QUERY="update  orders set restaurantId = ?, userId = ?, totalAmount = ?, modeOfPayment = ?, status = ? where orderId = ?";
		return UPDATE_QUERY;
	}
	
	public static String deleteQuery() {
		final String DELETE_QUERY="delete from orders where orderId = ?";
		return DELETE_QUERY;
	}
	
	public static String selectAll() {
		final String SELECT_ALL_QUERY="select * from orders";
		return SELECT_ALL_QUERY;
	}
	
	public OrderDaoImplement() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(MyCredentials.url,MyCredentials.userName,MyCredentials.password);
	    	} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
	    	} 
		}

	@Override
	public int addOrder(Orders orders) {
		PreparedStatement pstat=null;
		int generatedId=0;
		try {
			pstat=con.prepareStatement(OrderDaoImplement.insertQuery(),Statement.RETURN_GENERATED_KEYS);
			pstat.setInt(1, orders.getRestaurantId());
			pstat.setInt(2, orders.getUserId());
			pstat.setFloat(3,orders.getTotalAmount());
			pstat.setString(4,orders.getModeOfPayment().name());
			pstat.setString(5,orders.getStatus().name());
			pstat.executeUpdate();
			ResultSet rs=pstat.getGeneratedKeys();
			if(rs.next()) {
				generatedId=rs.getInt(1);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return generatedId;
		
	}

	@Override
	public Orders getOrder(int orderId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		Orders orders=null;
		try {
			pstat=con.prepareStatement(OrderDaoImplement.selectQuery());
			pstat.setInt(1, orderId);
			rs=pstat.executeQuery();
			if(rs.next()) {
				int restaurantId=rs.getInt("restaurantId");
				int userId=rs.getInt("userId");
				float totalAmount=rs.getFloat("totalAmount");
				String modeOfPaymentStr=rs.getString("modeOfPayment");
				ModeOfPayment modeOfPayment=ModeOfPayment.valueOf(modeOfPaymentStr);
				String statusStr=rs.getString("status");
				Status status=Status.valueOf(statusStr);
				orders=new Orders(orderId, restaurantId, userId, totalAmount, modeOfPayment, status);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orders;
	}

	@Override
	public void updateOrder(Orders orders) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(OrderDaoImplement.updateQuery());
			pstat.setInt(1, orders.getRestaurantId());
			pstat.setInt(2, orders.getUserId());
			pstat.setFloat(3,orders.getTotalAmount());
			pstat.setString(4,orders.getModeOfPayment().name());
			pstat.setString(5,orders.getStatus().name());
			pstat.setInt(6, orders.getOrderId());
			pstat.executeUpdate();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrder(int orderId) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(OrderDaoImplement.deleteQuery());
			pstat.setInt(1, orderId);
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Orders> getAll() {
		Statement stat=null;
		ResultSet rs=null;
		Orders orders=null;
		ArrayList<Orders> orderList=new ArrayList<Orders>();
		try {
			stat=con.createStatement();
			rs=stat.executeQuery(OrderDaoImplement.selectAll());
			while(rs.next()) {
				int orderId=rs.getInt("orderId");
				int restaurantId=rs.getInt("restaurantId");
				int userId=rs.getInt("userId");
				float totalAmount=rs.getFloat("totalAmount");
				String modeOfPaymentStr=rs.getString("modeOfPayment");
				ModeOfPayment modeOfPayment=ModeOfPayment.valueOf(modeOfPaymentStr);
				String statusStr=rs.getString("status");
				Status status=Status.valueOf(statusStr);
				orders=new Orders(orderId, restaurantId, userId, totalAmount, modeOfPayment, status);
				orderList.add(orders);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderList;
		
	}
	
	
}
