package com.rcfood.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import com.rcfood.daoimpl.UserDaoImplement;
import com.rcfood.model.User;
@WebServlet("/SignInServlet")
public class SignInServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String userName=req.getParameter("userName");
		String password=req.getParameter("password");
		UserDaoImplement udi=new UserDaoImplement();
		User user=udi.getUserByUserName(userName);
		if(user!=null) {
			if(BCrypt.checkpw(password, user.getPassword())) {
				HttpSession session=req.getSession();
				session.setAttribute("CurrentUser",user);
				resp.sendRedirect("Restaurant.jsp");
			}else {
				resp.sendRedirect("SignIn.jsp?error=invalid"); 
			}
		}else {
			resp.sendRedirect("SignIn.jsp?error=notfound");
		}
		
	}

}
