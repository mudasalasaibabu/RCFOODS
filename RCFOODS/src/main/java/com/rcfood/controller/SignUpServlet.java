package com.rcfood.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rcfood.daoimpl.UserDaoImplement;
import com.rcfood.model.User;
@WebServlet("/SignUpServlet")
public class SignUpServlet extends HttpServlet{
@Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String userName=req.getParameter("userName");
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	long phoneNumber=Long.parseLong(req.getParameter("phoneNumber"));
	User user=new User();
	user.setUserName(userName);
	user.setEmail(email);
	user.setPassword(password);
	user.setPhoneNo(phoneNumber);
	UserDaoImplement udo=new UserDaoImplement();
	udo.addUser(user);
	resp.sendRedirect("SignIn.jsp");
}
}
