package com.rcfood.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rcfood.daoimpl.MenuDaoImplement;
import com.rcfood.daoimpl.RestaurantDaoImplement;
import com.rcfood.model.Menu;
import com.rcfood.model.Restaurant;
@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		RestaurantDaoImplement rdi=new RestaurantDaoImplement();
		Restaurant currentRestaurant=rdi.getRestaurant(restaurantId);
		MenuDaoImplement mdi=new MenuDaoImplement();
		List<Menu> m = mdi.getMenusByRestaurantId(restaurantId);
		HttpSession session=req.getSession();
		session.setAttribute("currentRestaurant", currentRestaurant);
		session.setAttribute("menuList", m);
		RequestDispatcher rd=req.getRequestDispatcher("Menu.jsp");
		rd.forward(req, resp);
	}

}
