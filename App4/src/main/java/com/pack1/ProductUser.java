package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/product")
public class ProductUser extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String productName = req.getParameter("pName");
		String productId = req.getParameter("pId");
		int productQty = Integer.parseInt(req.getParameter("pQty"));
		double productPrice = Double.parseDouble(req.getParameter("pPrice"));
		
		if(productQty < 5)
		{
			productPrice += productPrice * .10;
		}
		
		pw.print("<center><h3> <br>");
		pw.println("***** Product Details ***** <br>");
		pw.println("Product Name : "+productName+"<br>");
		pw.println("Product Id   : "+productId+"<br>");
		pw.println("Product Quy  : "+productQty+"<br>");
		pw.println("Product Price : "+productPrice+"<br>");
	}
}
