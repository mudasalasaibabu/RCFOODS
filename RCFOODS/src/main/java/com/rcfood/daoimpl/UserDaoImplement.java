package com.rcfood.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import com.rcfood.credentials.MyCredentials;
import com.rcfood.dao.UserDao;
import com.rcfood.model.Role;
import com.rcfood.model.User;


public class UserDaoImplement implements UserDao{
	private Connection con;
	
	public static String insertQuery() {
//		final String INSERT_QUERY="insert into user (name, email, phoneNo, address, userName, password, role) values(?,?,?,?,?,?,?)";
		final String INSERT_QUERY="insert into user (userName,email, password, phoneNo) values(?,?,?,?)";
		return INSERT_QUERY;
	}
	
	public static String selectQuery() {
		final String SELECT_QUERY="select * from user where userId = ?";
		return SELECT_QUERY;
	}
	
	public static String updateQuery() {
		final String UPDATE_QUERY="update  user set name = ?, email = ?, phoneNo = ?, address = ?, userName = ?, password = ?, role = ? where userId = ?";
		return UPDATE_QUERY;
	}
	
	public static String deleteQuery() {
		final String DELETE_QUERY="delete from user where userId = ?";
		return DELETE_QUERY;
	}
	
	public static String selectAll() {
		final String SELECT_ALL_QUERY="select * from user";
		return SELECT_ALL_QUERY;
	}
	
	public static String getUserByUserNameQuery() {
		final String SELECT_QUERY_BY_USERNAME="select * from user where userName = ?";
		return SELECT_QUERY_BY_USERNAME;
	}
	
	public UserDaoImplement() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection(MyCredentials.url,MyCredentials.userName,MyCredentials.password);
	    	} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
	    	} 
		}

	@Override
	public void addUser(User user) {
	PreparedStatement pstat=null;
	try {
		pstat=con.prepareStatement(UserDaoImplement.insertQuery());
//		pstat.setString(1,user.getName());
//		pstat.setString(2,user.getEmail());
//		pstat.setInt(3,user.getPhoneNo());
//		pstat.setString(4,user.getAddress());
//		pstat.setString(5,user.getUserName());
//		pstat.setString(6,user.getPassword());
//		pstat.setString(7,user.getRole().name());
		pstat.setString(1,user.getUserName());
		pstat.setString(2,user.getEmail());
		String hasedPassword=BCrypt.hashpw(user.getPassword(),BCrypt.gensalt());
		pstat.setString(3,hasedPassword);
		pstat.setLong(4,user.getPhoneNo());
		pstat.executeUpdate();
	}catch (SQLException e) {
		e.printStackTrace();
	}
	}

	
	@Override
	public User getUser(int userId) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		User user=null;
		try {
			pstat=con.prepareStatement(UserDaoImplement.selectQuery());
			pstat.setInt(1, userId);
			rs=pstat.executeQuery();
			if(rs.next()) {
				String name=rs.getString("name");
				String email=rs.getString("email");
				long phoneNo=rs.getLong("phoneNo");
				String address=rs.getString("address");
				String userName=rs.getString("userName");
				String password=rs.getString("password");
				String roleStr=rs.getString("role");
				Role role=Role.valueOf(roleStr);
				Timestamp ts1=rs.getTimestamp("createdDate");
				Date createdDate=new Date(ts1.getTime());
				Timestamp ts2=rs.getTimestamp("lastLogin");
				Date lastLogin=new Date(ts2.getTime());
				user=new User(userId,name, email, phoneNo, address, userName, password,role,createdDate,lastLogin);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return user;
	}

	@Override
	public void updateUser(User user) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(UserDaoImplement.updateQuery());
			pstat.setString(1,user.getName());
			pstat.setString(2,user.getEmail());
			pstat.setLong(3,user.getPhoneNo());
			pstat.setString(4,user.getAddress());
			pstat.setString(5,user.getUserName());
			pstat.setString(6,user.getPassword());
			pstat.setString(7,user.getRole().name());
			pstat.setInt(8,user.getUserId());
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int userId) {
		PreparedStatement pstat=null;
		try {
			pstat=con.prepareStatement(UserDaoImplement.deleteQuery());
			pstat.setInt(1,userId);
			pstat.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<User> getAll() {
		Statement stat=null;
		User user=null;
		ResultSet rs=null;
		ArrayList<User> userList=new ArrayList<User>();
		try {
			stat=con.createStatement();
			rs=stat.executeQuery(UserDaoImplement.selectAll());
			while(rs.next()) {
				int userId=rs.getInt("userId");
				String name=rs.getString("name");
				String email=rs.getString("email");
				long phoneNo=rs.getLong("phoneNo");
				String address=rs.getString("address");
				String userName=rs.getString("userName");
				String password=rs.getString("password");
				String roleStr=rs.getString("role");
				Role role=Role.valueOf(roleStr);
				Timestamp ts1=rs.getTimestamp("createdDate");
				Date createdDate=new Date(ts1.getTime());
				Timestamp ts2=rs.getTimestamp("lastLogin");
				Date lastLogin=new Date(ts2.getTime());
				user=new User(userId,name, email, phoneNo, address, userName, password,role,createdDate,lastLogin);
				userList.add(user);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return userList;
	}

	@Override
	public User getUserByUserName(String userName) {
		PreparedStatement pstat=null;
		ResultSet rs=null;
		User user=null;
		try {
			pstat=con.prepareStatement(UserDaoImplement.getUserByUserNameQuery());
			pstat.setString(1,userName);
			rs=pstat.executeQuery();
			if(rs.next()) {
				int userId=rs.getInt("userId");
				String name=rs.getString("name");
				String email=rs.getString("email");
				long phoneNo=rs.getLong("phoneNo");
				String address=rs.getString("address");
				String password=rs.getString("password");
				String roleStr=rs.getString("role");
				Role role=Role.valueOf(roleStr);
				Timestamp ts1=rs.getTimestamp("createdDate");
				Date createdDate=new Date(ts1.getTime());
				Timestamp ts2=rs.getTimestamp("lastLogin");
				Date lastLogin=new Date(ts2.getTime());
				user=new User(userId,name, email, phoneNo, address, userName, password,role,createdDate,lastLogin);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return user;
	}

}
