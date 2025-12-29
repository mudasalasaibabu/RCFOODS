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
import com.rcfood.dao.OrderHistoryDao;
import com.rcfood.model.OrderHistory;

public class OrderHistoryDaoImplement implements OrderHistoryDao {

    private Connection con;

    // Insert query
    public static String insertQuery() {
        final String INSERT_QUERY = "INSERT INTO OrderHistory(orderId, userId) VALUES(?, ?)";
        return INSERT_QUERY;
    }

    // Select single
    public static String selectQuery() {
        final String SELECT_QUERY = "SELECT * FROM OrderHistory WHERE orderHistoryId = ?";
        return SELECT_QUERY;
    }

    // Update
    public static String updateQuery() {
        final String UPDATE_QUERY = "UPDATE OrderHistory SET orderId = ?, userId = ? WHERE orderHistoryId = ?";
        return UPDATE_QUERY;
    }

    // Delete
    public static String deleteQuery() {
        final String DELETE_QUERY = "DELETE FROM OrderHistory WHERE orderHistoryId = ?";
        return DELETE_QUERY;
    }

    // Select all
    public static String selectAll() {
        final String SELECT_ALL_QUERY = "SELECT * FROM OrderHistory";
        return SELECT_ALL_QUERY;
    }

    // Constructor - connect DB
    public OrderHistoryDaoImplement() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(MyCredentials.url, MyCredentials.userName, MyCredentials.password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addOrderHistory(OrderHistory orderHistory) {
        try (PreparedStatement pstat = con.prepareStatement(OrderHistoryDaoImplement.insertQuery())) {
            pstat.setInt(1, orderHistory.getOrderId());
            pstat.setInt(2, orderHistory.getUserId());
            pstat.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderHistory getOrderHistory(int orderHistoryId) {
        OrderHistory orderHistory = null;
        try (PreparedStatement pstat = con.prepareStatement(OrderHistoryDaoImplement.selectQuery())) {
            pstat.setInt(1, orderHistoryId);
            try (ResultSet rs = pstat.executeQuery()) {
                if (rs.next()) {
                    int orderId = rs.getInt("orderId");
                    int userId = rs.getInt("userId");
                    orderHistory = new OrderHistory(orderHistoryId, orderId, userId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderHistory;
    }

    @Override
    public void updateOrderHistory(OrderHistory orderHistory) {
        try (PreparedStatement pstat = con.prepareStatement(OrderHistoryDaoImplement.updateQuery())) {
            pstat.setInt(1, orderHistory.getOrderId());
            pstat.setInt(2, orderHistory.getUserId());
            pstat.setInt(3, orderHistory.getOrderHistoryId());
            pstat.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderHistory(int orderHistoryId) {
        try (PreparedStatement pstat = con.prepareStatement(OrderHistoryDaoImplement.deleteQuery())) {
            pstat.setInt(1, orderHistoryId);
            pstat.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OrderHistory> getAll() {
        List<OrderHistory> orderHistoryList = new ArrayList<>();
        try (Statement stat = con.createStatement();
             ResultSet rs = stat.executeQuery(OrderHistoryDaoImplement.selectAll())) {

            while (rs.next()) {
                int orderHistoryId = rs.getInt("orderHistoryId");
                int orderId = rs.getInt("orderId");
                int userId = rs.getInt("userId");
                orderHistoryList.add(new OrderHistory(orderHistoryId, orderId, userId));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderHistoryList;
    }
}
