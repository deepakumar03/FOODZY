package com.tap.controller;

import java.io.IOException;
import java.util.List;

import com.tap.DaoImp.MenuDAOImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuController extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		MenuDAOImpl menuDAO = new MenuDAOImpl();
		int menulist = Integer.parseInt(req.getParameter("restaurantId"));
		List<Menu> menusByRestaurant = menuDAO.getMenusByRestaurant(menulist);
		
		req.setAttribute("menuList", menusByRestaurant);
		
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		
		
		
		
	}

}
