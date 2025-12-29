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

import com.rcfood.daoimpl.RestaurantDaoImplement;
import com.rcfood.model.Restaurant;
@WebServlet("/RestaurantServlet")
public class RestaurantServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RestaurantDaoImplement rdi=new RestaurantDaoImplement();
		List<Restaurant> al=rdi.getAll();
		HttpSession session=req.getSession();
		session.setAttribute("restaurantList", al);
		RequestDispatcher rd=req.getRequestDispatcher("Restaurant.jsp");
		rd.forward(req, resp);
		
	}
}
