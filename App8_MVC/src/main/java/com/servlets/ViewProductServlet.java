package com.servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.ViewProductDAO;
import com.bean.ProductBean;

public class ViewProductServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		ArrayList<ProductBean> al = new ViewProductDAO().getProductData();
		
		req.setAttribute("data", al);
		req.getRequestDispatcher("ViewProduct.jsp").forward(req, res);
	}
}
