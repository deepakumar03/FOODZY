package com.tap.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.tap.DaoImp.MenuDAOImpl;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		String action = req.getParameter("action");

		HttpSession session = req.getSession();

		Map<Integer, Integer> cart =
				(Map<Integer, Integer>) session.getAttribute("cart");

		if (cart == null) {
			cart = new HashMap<Integer, Integer>();
		}

		/* ================= ADD ================= */

		if ("add".equals(action)) {

			int menuId = Integer.parseInt(req.getParameter("menuId"));

			if (cart.containsKey(menuId)) {
				cart.put(menuId, cart.get(menuId) + 1);
			} else {
				cart.put(menuId, 1);
			}

			session.setAttribute("cart", cart);

			String restaurantId = req.getParameter("restaurantId");

			resp.sendRedirect("menu?restaurantId=" + restaurantId);

			return;
		}

		/* ================= VIEW CART ================= */

		if ("view".equals(action)) {

			session.setAttribute("cart", cart);

			MenuDAOImpl menuDAO = new MenuDAOImpl();

			Map<Integer, Menu> cartMenus =
					new HashMap<Integer, Menu>();

			for (Integer menuId : cart.keySet()) {

				Menu menu = menuDAO.getMenu(menuId);

				if (menu != null) {
					cartMenus.put(menuId, menu);
				}
			}

			session.setAttribute("cartMenus", cartMenus);

			resp.sendRedirect("cart.jsp");

			return;
		}

		/* ================= INCREASE ================= */

		if ("increase".equals(action)) {

			int menuId =
					Integer.parseInt(req.getParameter("menuId"));

			if (cart.containsKey(menuId)) {

				cart.put(
						menuId,
						cart.get(menuId) + 1
				);
			}

			session.setAttribute("cart", cart);

			String restaurantId =
					req.getParameter("restaurantId");

			resp.sendRedirect(
					"menu?restaurantId=" + restaurantId
			);

			return;
		}

		/* ================= DECREASE ================= */

		if ("decrease".equals(action)) {

			int menuId =
					Integer.parseInt(req.getParameter("menuId"));

			if (cart.containsKey(menuId)) {

				int quantity = cart.get(menuId);

				if (quantity > 1) {

					cart.put(
							menuId,
							quantity - 1
					);

				} else {

					cart.remove(menuId);
				}
			}

			session.setAttribute("cart", cart);

			String restaurantId =
					req.getParameter("restaurantId");

			resp.sendRedirect(
					"menu?restaurantId=" + restaurantId
			);

			return;
		}

		/* ================= REMOVE ================= */

		if ("remove".equals(action)) {

			int menuId =
					Integer.parseInt(req.getParameter("menuId"));

			cart.remove(menuId);

			session.setAttribute("cart", cart);

			resp.sendRedirect("cart.jsp");

			return;
		}
	}
}