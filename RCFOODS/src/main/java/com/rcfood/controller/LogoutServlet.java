package com.rcfood.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.rcfood.model.Restaurant;
@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session!=null) {
			List<Restaurant>restaurantList=(List<Restaurant>)session.getAttribute("restaurantList");
			session.invalidate();
			HttpSession newSession=req.getSession(true);
			newSession.setAttribute("restaurantList",restaurantList);
		}
		resp.sendRedirect("Restaurant.jsp");
	}
}
