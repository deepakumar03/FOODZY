package com.tap.Dao;

import java.util.List;

import com.tap.model.User;

public interface UserDao {

	void addUser(User user);

	User getUser(int userId);

	User getUser(String username);

	void updateUser(User user);

	void deleteUser(int userId);

	List<User> getAllUsers();
}