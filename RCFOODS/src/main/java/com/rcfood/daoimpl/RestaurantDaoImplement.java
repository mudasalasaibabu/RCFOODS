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
import com.rcfood.dao.RestaurantDao;
import com.rcfood.model.Restaurant;
import com.rcfood.model.User;

public class RestaurantDaoImplement implements RestaurantDao{
	private Connection con;

	public static String insertQuery() {
		final String INSERT_QUERY="insert into restaurant(name, imagePath, ratings, eta, cuisineType, address, isActive, restaurantOwnerId) values(?,?,?,?,?,?,?,?)";
		return INSERT_QUERY;
	}
	
	public static String selectQuery() {
		final String SELECT_QUERY="select * from restaurant where restaurantId = ?";
		return SELECT_QUERY;
	}
	
	public static String updateQuery() {
		final String UPDATE_QUERY="update  restaurant set name = ?, imagePath = ?, ratings = ?, eta = ?, cuisineType = ?, address = ?, isActive = ?, restaurantOwnerId = ? where restaurantId = ?";
		return UPDATE_QUERY;
	}
	
	public static String deleteQuery() {
		final String DELETE_QUERY="delete from restaurant where restaurantId = ?";
		return DELETE_QUERY;
	}
	
	public static String selectAll() {
		final String SELECT_ALL_QUERY="select * from Restaurant";
		return SELECT_ALL_QUERY;
	}
	
	public RestaurantDaoImplement() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(MyCredentials.url,MyCredentials.userName,MyCredentials.password);
			 if(con != null) {
		            System.out.println("Database connected successfully!");
		        } else {
		            System.out.println("Connection is null!");
		        }
	    	} catch (ClassNotFoundException | SQLException e) {
			System.out.println("Database connection failed!");
	        e.printStackTrace();
	
	    	}
	}

	@Override
	public void addRestaurant(Restaurant restaurant) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(RestaurantDaoImplement.insertQuery());
			pstat.setString(1,restaurant.getName());
			pstat.setString(2,restaurant.getImagePath());
			pstat.setFloat(3,restaurant.getRatings() );
			pstat.setInt(4,restaurant.getEta());
			pstat.setString(5,restaurant.getCuisineType());
			pstat.setString(6,restaurant.getAddress());
			pstat.setBoolean(7,restaurant.isActive());
			pstat.setInt(8,restaurant.getRestaurantOwnerId());
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		Restaurant restaurant=null;
		try {
			pstat=con.prepareStatement(RestaurantDaoImplement.selectQuery());
			pstat.setInt(1, restaurantId);
			rs=pstat.executeQuery();
			if(rs.next()) {
				String name=rs.getString("name");
				String imagePath=rs.getString("imagePath");
				float ratings=rs.getFloat("ratings");
				int eta=rs.getInt("eta");
				String cuisineType=rs.getString("cuisineType");
				String address=rs.getString("address");
				boolean isActive=rs.getBoolean("isActive");
				int restaurantOwnerId=rs.getInt("restaurantOwnerId");
				restaurant=new Restaurant(restaurantId,name, imagePath, ratings, eta, cuisineType, address, isActive, restaurantOwnerId);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(RestaurantDaoImplement.updateQuery());
			pstat.setString(1,restaurant.getName());
			pstat.setString(2,restaurant.getImagePath());
			pstat.setFloat(3,restaurant.getRatings() );
			pstat.setInt(4,restaurant.getEta());
			pstat.setString(5,restaurant.getCuisineType());
			pstat.setString(6,restaurant.getAddress());
			pstat.setBoolean(7,restaurant.isActive());
			pstat.setInt(8,restaurant.getRestaurantOwnerId());
			pstat.setInt(9,restaurant.getRestaurantId());
			pstat.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(RestaurantDaoImplement.deleteQuery());
			pstat.setInt(1,restaurantId);
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurant> getAll() {
		Statement stat=null;
		Restaurant restaurant=null;
		ResultSet rs=null;
		ArrayList<Restaurant> restaurantList=new ArrayList<Restaurant>();
		try {
			stat=con.createStatement();
			rs=stat.executeQuery(RestaurantDaoImplement.selectAll());
			while(rs.next()) {
				int restaurantId=rs.getInt("restaurantId");
				String name=rs.getString("name");
				String imagePath=rs.getString("imagePath");
				float ratings=rs.getFloat("ratings");
				int eta=rs.getInt("eta");
				String cuisineType=rs.getString("cuisineType");
				String address=rs.getString("address");
				boolean isActive=rs.getBoolean("isActive");
				int restaurantOwnerId=rs.getInt("restaurantOwnerId");
				restaurant=new Restaurant(restaurantId,name, imagePath, ratings, eta, cuisineType, address, isActive, restaurantOwnerId);
				restaurantList.add(restaurant);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurantList;
	}

}
