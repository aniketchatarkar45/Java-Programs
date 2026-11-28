package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/es5")
public class EvenServlet extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		int num = Integer.parseInt(req.getParameter("num"));
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		if(num%2 == 0)
		{
			pw.println("<center> <h1>");
			pw.println(num+" is Even number </h1></center> <br><br>");
		}
		else {
			pw.println("<center> <h1>");
			pw.println(num+" is NOT a Even number </h1></center> <br><br>");
		}
		
		//it will again redirect to the input5.html page
		RequestDispatcher rd = req.getRequestDispatcher("input5.html");
		rd.include(req, res);
	}
}
