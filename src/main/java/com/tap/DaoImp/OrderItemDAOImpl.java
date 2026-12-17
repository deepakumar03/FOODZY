package com.tap.DaoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.OrderItemDao;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDao {

	@Override
	public void addOrderItem(OrderItem orderItem) {

		String query = "INSERT INTO orderitem(orderId, menuId, quantity, price) VALUES (?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderItem.getOrderId());
			pstmt.setInt(2, orderItem.getMenuId());
			pstmt.setInt(3, orderItem.getQuantity());
			pstmt.setDouble(4, orderItem.getPrice());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {

		String query = "SELECT * FROM orderitem WHERE orderItemId = ?";
		OrderItem orderItem = null;

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderItemId);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {

				orderItem = new OrderItem();

				orderItem.setOrderItemId(rs.getInt("orderItemId"));
				orderItem.setOrderId(rs.getInt("orderId"));
				orderItem.setMenuId(rs.getInt("menuId"));
				orderItem.setQuantity(rs.getInt("quantity"));
				orderItem.setPrice(rs.getDouble("price"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItem;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {

		String query = "UPDATE orderitem SET orderId = ?, menuId = ?, quantity = ?, price = ? WHERE orderItemId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderItem.getOrderId());
			pstmt.setInt(2, orderItem.getMenuId());
			pstmt.setInt(3, orderItem.getQuantity());
			pstmt.setDouble(4, orderItem.getPrice());
			pstmt.setInt(5, orderItem.getOrderItemId());

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteOrderItem(int orderItemId) {

		String query = "DELETE FROM orderitem WHERE orderItemId = ?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderItemId);

			pstmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<OrderItem> getAllOrderItems() {

		String query = "SELECT * FROM orderitem";
		List<OrderItem> orderItems = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				OrderItem orderItem = new OrderItem();

				orderItem.setOrderItemId(rs.getInt("orderItemId"));
				orderItem.setOrderId(rs.getInt("orderId"));
				orderItem.setMenuId(rs.getInt("menuId"));
				orderItem.setQuantity(rs.getInt("quantity"));
				orderItem.setPrice(rs.getDouble("price"));

				orderItems.add(orderItem);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItems;
	}

	@Override
	public List<OrderItem> getOrderItemsByOrder(int orderId) {

		String query = "SELECT * FROM orderitem WHERE orderId = ?";
		List<OrderItem> orderItems = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, orderId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				OrderItem orderItem = new OrderItem();

				orderItem.setOrderItemId(rs.getInt("orderItemId"));
				orderItem.setOrderId(rs.getInt("orderId"));
				orderItem.setMenuId(rs.getInt("menuId"));
				orderItem.setQuantity(rs.getInt("quantity"));
				orderItem.setPrice(rs.getDouble("price"));

				orderItems.add(orderItem);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItems;
	}

	@Override
	public List<OrderItem> getOrderItemsByMenu(int menuId) {

		String query = "SELECT * FROM orderitem WHERE menuId = ?";
		List<OrderItem> orderItems = new ArrayList<>();

		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(query)) {

			pstmt.setInt(1, menuId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				OrderItem orderItem = new OrderItem();

				orderItem.setOrderItemId(rs.getInt("orderItemId"));
				orderItem.setOrderId(rs.getInt("orderId"));
				orderItem.setMenuId(rs.getInt("menuId"));
				orderItem.setQuantity(rs.getInt("quantity"));
				orderItem.setPrice(rs.getDouble("price"));

				orderItems.add(orderItem);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItems;
	}
}