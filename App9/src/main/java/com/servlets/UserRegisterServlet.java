package com.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.UserRegisterDAO;
import com.bean.UserBean;

@WebServlet("/reg")
public class UserRegisterServlet extends HttpServlet
{
	@Override 
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		UserBean ub = new UserBean();
		
		ub.setUserName(req.getParameter("uname"));
		ub.setPassword(req.getParameter("upass"));
		ub.setFirstName(req.getParameter("fname"));
		ub.setLastName(req.getParameter("lname"));
		ub.setMailId(req.getParameter("umail"));
		ub.setPhone(req.getParameter("uphone"));
		
		int rowCount = new UserRegisterDAO().insertUserData(ub);
		
		if(rowCount == 0)
		{
			throw new RuntimeException("User data insertion FAILED!!");
		}
		else
		{
			req.setAttribute("msg", "User Registered!!!");
			req.getRequestDispatcher("Register.jsp").forward(req, res);
		}
	}
}
