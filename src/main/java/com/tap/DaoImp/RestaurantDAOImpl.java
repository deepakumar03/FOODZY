package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.RestaurantDao;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDao {

	@Override
	public void addRestaurant(Restaurant restaurant) {

		String query = "INSERT INTO restaurant(name, cuisineType, deliveryTime, address, adminUserId, rating, isActive, imagePath) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setString(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserId());
			pstmt.setDouble(6, restaurant.getRating());
			pstmt.setBoolean(7, restaurant.isActive());
			pstmt.setString(8, restaurant.getImagePath());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {

		String query = "SELECT * FROM restaurant WHERE restaurantId = ?";
		Restaurant restaurant = null;

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, restaurantId);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {

				restaurant = new Restaurant();

				restaurant.setRestaurantId(rs.getInt("restaurantId"));
				restaurant.setName(rs.getString("name"));
				restaurant.setCuisineType(rs.getString("cuisineType"));
				restaurant.setDeliveryTime(rs.getString("deliveryTime"));
				restaurant.setAddress(rs.getString("address"));
				restaurant.setAdminUserId(rs.getInt("adminUserId"));
				restaurant.setRating(rs.getDouble("rating"));
				restaurant.setActive(rs.getBoolean("isActive"));
				restaurant.setImagePath(rs.getString("imagePath"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {

		String query = "UPDATE restaurant SET name = ?, cuisineType = ?, deliveryTime = ?, address = ?, adminUserId = ?, rating = ?, isActive = ?, imagePath = ? WHERE restaurantId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setString(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserId());
			pstmt.setDouble(6, restaurant.getRating());
			pstmt.setBoolean(7, restaurant.isActive());
			pstmt.setString(8, restaurant.getImagePath());
			pstmt.setInt(9, restaurant.getRestaurantId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteRestaurant(int restaurantId) {

		String query = "DELETE FROM restaurant WHERE restaurantId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, restaurantId);

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Restaurant> getAllRestaurants() {

		String query = "SELECT * FROM restaurant";

		List<Restaurant> restaurants = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				Restaurant restaurant = new Restaurant();

				restaurant.setRestaurantId(rs.getInt("restaurantId"));
				restaurant.setName(rs.getString("name"));
				restaurant.setCuisineType(rs.getString("cuisineType"));
				restaurant.setDeliveryTime(rs.getString("deliveryTime"));
				restaurant.setAddress(rs.getString("address"));
				restaurant.setAdminUserId(rs.getInt("adminUserId"));
				restaurant.setRating(rs.getDouble("rating"));
				restaurant.setActive(rs.getBoolean("isActive"));
				restaurant.setImagePath(rs.getString("imagePath"));

				restaurants.add(restaurant);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurants;
	}
}