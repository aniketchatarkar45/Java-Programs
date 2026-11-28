package com.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DAO.AddProductDAO;
import com.bean.ProductBean;

@WebServlet("/apd")
public class AddProductServlet extends HttpServlet
{
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
	{
		ProductBean pb = new ProductBean();
		
		pb.setProductCode(req.getParameter("pCode"));
		pb.setProductName(req.getParameter("pName"));
		pb.setProductCompany(req.getParameter("pCompany"));
		pb.setProductPrice(req.getParameter("pPrice"));
		pb.setProductQty(req.getParameter("pQty"));
		
		int rowCount = new AddProductDAO().insertProdData(pb);
		
		if(rowCount == 0)
		{
			throw new RuntimeException("Data NOT inserted!!!");
		}
		else
		{
			req.setAttribute("data", "Product Data Inserted");
			req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
		}
	}
}
