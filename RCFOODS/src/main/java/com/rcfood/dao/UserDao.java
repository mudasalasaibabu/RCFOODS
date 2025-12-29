package com.rcfood.dao;

import java.util.List;

import com.rcfood.model.User;

public interface UserDao {
void addUser(User user);
User getUser(int userId);
void updateUser(User user);
void deleteUser(int userId);
List<User> getAll();
User getUserByUserName(String userName);
}
