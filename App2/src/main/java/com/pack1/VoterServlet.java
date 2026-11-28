package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs1")
public class VoterServlet extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String v_name = req.getParameter("uname");
		String v_date = req.getParameter("udate");
		String v_city = req.getParameter("ucity");
		
		String[] year = v_date.split("-");
		String result = year[2];
		
		int age = 2026 - Integer.parseInt(result);
		
		pw.println("<center><h1>");
		if(age >= 18)
		{
			pw.println("<span style='color:green;'>"+v_name+" you are Eligible for Vote in "+v_city+"</span>");
		}
		else {
			pw.println("<span style='color:red;'>"+v_name+" you are NOT Eligible for vote"+"</span>");
		}
	
		pw.println("</h1></center>");
	}
}
