package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs5")
public class FactorialServlet extends GenericServlet
{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{	
		int number = Integer.parseInt(req.getParameter("num"));
		
		int fact = 1;
		
		for(int i=1; i<=number; i++)
		{
			fact = fact * i;
		}
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<center> <h1>");
		pw.println("The Factorial is : "+fact+" <br><br></h1></center>");
		
		//it will again redirect to the input5.html page
		RequestDispatcher rd = req.getRequestDispatcher("input5.html");
		rd.include(req, res);
	}
}
