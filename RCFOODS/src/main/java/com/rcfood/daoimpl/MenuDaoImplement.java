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
import com.rcfood.dao.MenuDao;
import com.rcfood.model.Menu;
import com.rcfood.model.Restaurant;

public class MenuDaoImplement implements MenuDao{
	private Connection con;
	
	public static String insertQuery() {
		final String INSERT_QUERY="insert into menu(name, price, description, imagePath, isAvailable, restaurantId, ratings) values(?,?,?,?,?,?,?)";
		return INSERT_QUERY;
	}
	
	
	public static String selectQuery() {
		final String SELECT_QUERY="select * from menu where menuId = ?";
		return SELECT_QUERY;
	}
	
	public static String updateQuery() {
		final String UPDATE_QUERY="update  menu set name = ?, price = ?, description = ?, imagePath = ?, isAvailable = ?, restaurantId = ?, ratings = ? where menuId = ?";
		return UPDATE_QUERY;
	}
	
	public static String deleteQuery() {
		final String DELETE_QUERY="delete from menu where menuId = ?";
		return DELETE_QUERY;
	}
	
	public static String selectAll() {
		final String SELECT_ALL_QUERY="select * from menu";
		return SELECT_ALL_QUERY;
	}
	
	public static String selectAllByRestaurantId() {
		final String SELECT_ALL_QUERY_BY_RID="select * from menu where restaurantId = ?";
		return SELECT_ALL_QUERY_BY_RID;
	}
	
	public MenuDaoImplement() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(MyCredentials.url,MyCredentials.userName,MyCredentials.password);
	    	} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
	    	}
	}

	@Override
	public void addMenu(Menu menu) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(MenuDaoImplement.insertQuery());
			pstat.setString(1,menu.getName());
			pstat.setFloat(2,menu.getPrice());
			pstat.setString(3,menu.getDescription());
			pstat.setString(4,menu.getImagePath());
			pstat.setBoolean(5,menu.getIsAvailable());
			pstat.setInt(6, menu.getRestaurantId());
			pstat.setFloat(7,menu.getRatings());
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Menu getMenu(int menuId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		Menu menu=null;
		try {
			pstat=con.prepareStatement(MenuDaoImplement.selectQuery());
			pstat.setInt(1, menuId);
			rs=pstat.executeQuery();
			if(rs.next()) {
				String name=rs.getString("name");
				float price=rs.getFloat("price");
				String description=rs.getString("description");
				String imagePath=rs.getString("imagePath");
				boolean isAvailable=rs.getBoolean("isAvailable");
				int restaurantId=rs.getInt("restaurantId");
				float ratings=rs.getFloat("ratings");
				menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menu;
	}

	@Override
	public void updateMenu(Menu menu) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(MenuDaoImplement.updateQuery());
			pstat.setString(1,menu.getName());
			pstat.setFloat(2,menu.getPrice());
			pstat.setString(3,menu.getDescription());
			pstat.setString(4,menu.getImagePath());
			pstat.setBoolean(5,menu.getIsAvailable());
			pstat.setInt(6, menu.getRestaurantId());
			pstat.setFloat(7,menu.getRatings());
			pstat.setInt(8,menu.getMenuId());
			pstat.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(int menuId) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(MenuDaoImplement.deleteQuery());
			pstat.setInt(1, menuId);
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Menu> getAll() {
		Statement stat=null;
		Menu menu=null;
		ResultSet rs=null;
		ArrayList<Menu> menuList=new ArrayList<Menu>();
		try {
			stat=con.createStatement();
			rs=stat.executeQuery(MenuDaoImplement.selectAll());
			while(rs.next()) {
				int menuId=rs.getInt("menuId");
				String name=rs.getString("name");
				float price=rs.getFloat("price");
				String description=rs.getString("description");
				String imagePath=rs.getString("imagePath");
				boolean isAvailable=rs.getBoolean("isAvailable");
				int restaurantId=rs.getInt("restaurantId");
				float ratings=rs.getFloat("ratings");
				menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
				menuList.add(menu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menuList;
	}


	@Override
	public List<Menu> getMenusByRestaurantId(int restaurantId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		Menu menu=null;
		ArrayList<Menu> menuList=new ArrayList<Menu>();
		try {
			pstat=con.prepareStatement(MenuDaoImplement.selectAllByRestaurantId());
			pstat.setInt(1, restaurantId);
			rs=pstat.executeQuery();
			while(rs.next()) {
				int menuId=rs.getInt("menuId");
				String name=rs.getString("name");
				float price=rs.getFloat("price");
				String description=rs.getString("description");
				String imagePath=rs.getString("imagePath");
				boolean isAvailable=rs.getBoolean("isAvailable");
				float ratings=rs.getFloat("ratings");
				menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
				menuList.add(menu);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return menuList;
	}

}
