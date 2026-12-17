package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.OrderDao;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDAOImpl implements OrderDao {

	@Override
	public void addOrder(Order order) {

		String query = "INSERT INTO orders(userId, restaurantId, totalAmount, status, paymentMethod, deliveryAddress) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setDouble(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMethod());
			pstmt.setString(6, order.getDeliveryAddress());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Order getOrder(int orderId) {

		String query = "SELECT * FROM orders WHERE orderId = ?";
		Order order = null;

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderId);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {

				order = new Order();

				order.setOrderId(rs.getInt("orderId"));
				order.setUserId(rs.getInt("userId"));
				order.setRestaurantId(rs.getInt("restaurantId"));
				order.setTotalAmount(rs.getDouble("totalAmount"));
				order.setStatus(rs.getString("status"));
				order.setPaymentMethod(rs.getString("paymentMethod"));
				order.setOrderDate(rs.getTimestamp("orderDate"));
				order.setDeliveryAddress(rs.getString("deliveryAddress"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return order;
	}

	@Override
	public void updateOrder(Order order) {

		String query = "UPDATE orders SET userId = ?, restaurantId = ?, totalAmount = ?, status = ?, paymentMethod = ?, deliveryAddress = ? WHERE orderId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setDouble(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMethod());
			pstmt.setString(6, order.getDeliveryAddress());
			pstmt.setInt(7, order.getOrderId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrder(int orderId) {

		String query = "DELETE FROM orders WHERE orderId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderId);

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Order> getAllOrders() {

		String query = "SELECT * FROM orders";
		List<Order> orders = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				Order order = new Order();

				order.setOrderId(rs.getInt("orderId"));
				order.setUserId(rs.getInt("userId"));
				order.setRestaurantId(rs.getInt("restaurantId"));
				order.setTotalAmount(rs.getDouble("totalAmount"));
				order.setStatus(rs.getString("status"));
				order.setPaymentMethod(rs.getString("paymentMethod"));
				order.setOrderDate(rs.getTimestamp("orderDate"));
				order.setDeliveryAddress(rs.getString("deliveryAddress"));

				orders.add(order);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}

	@Override
	public List<Order> getOrdersByUser(int userId) {

		String query = "SELECT * FROM orders WHERE userId = ?";
		List<Order> orders = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, userId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				Order order = new Order();

				order.setOrderId(rs.getInt("orderId"));
				order.setUserId(rs.getInt("userId"));
				order.setRestaurantId(rs.getInt("restaurantId"));
				order.setTotalAmount(rs.getDouble("totalAmount"));
				order.setStatus(rs.getString("status"));
				order.setPaymentMethod(rs.getString("paymentMethod"));
				order.setOrderDate(rs.getTimestamp("orderDate"));
				order.setDeliveryAddress(rs.getString("deliveryAddress"));

				orders.add(order);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}

	@Override
	public List<Order> getOrdersByRestaurant(int restaurantId) {

		String query = "SELECT * FROM orders WHERE restaurantId = ?";
		List<Order> orders = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, restaurantId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				Order order = new Order();

				order.setOrderId(rs.getInt("orderId"));
				order.setUserId(rs.getInt("userId"));
				order.setRestaurantId(rs.getInt("restaurantId"));
				order.setTotalAmount(rs.getDouble("totalAmount"));
				order.setStatus(rs.getString("status"));
				order.setPaymentMethod(rs.getString("paymentMethod"));
				order.setOrderDate(rs.getTimestamp("orderDate"));
				order.setDeliveryAddress(rs.getString("deliveryAddress"));

				orders.add(order);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}
}