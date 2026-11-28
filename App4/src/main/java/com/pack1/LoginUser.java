package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/login")
public class LoginUser extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{	
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String userName = req.getParameter("uName");
		String password = req.getParameter("uPass");
		
		
		if(userName.equals("Aniket") && password.equals("java is awersome"))
		{
			pw.println("<center> <h3>");
			pw.println("<span style='color:green;'>"+userName+" You did the TASK!!!!"+"</span>");
		}
		else
		{
			pw.println("<center> <h3>");
			pw.println("<span style='color:red;'>"+userName+" Invalid credentials!!!!"+"</span");
		}
	}
}
