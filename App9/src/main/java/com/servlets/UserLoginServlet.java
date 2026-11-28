package com.servlets;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.UserLoginDAO;
import com.bean.UserBean;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet
{
	@Override 
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		UserBean ub = new UserLoginDAO().checkLogin(req.getParameter("uName").trim(), req.getParameter("uPass").trim());
		
		
		if(ub==null) {
			req.setAttribute("msg", "Invalid Credentials!!");
			req.getRequestDispatcher("Register.jsp").forward(req, res);
		}
		else {
			ServletContext context = req.getServletContext();
			context.setAttribute("ubean", ub);
			Cookie ck = new Cookie("ck1", ub.getFirstName());
			res.addCookie(ck);
			req.getRequestDispatcher("Home.jsp").forward(req, res);
		}
		
	}
}
