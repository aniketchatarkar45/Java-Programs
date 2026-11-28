package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs3")
public class EmpServlet extends GenericServlet
{
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException 
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		String empName = req.getParameter("eName");
		String empId = req.getParameter("eId");
		double empSal = Double.parseDouble(req.getParameter("eSal"));
		int empExp = Integer.parseInt(req.getParameter("eExp"));
		
		if(empExp >= 5)
		{
			empSal = empSal + (empSal * 0.10);
		}
		
		pw.println("<center> <h2>");
		pw.println("***** Employee Details *****<br>");
		pw.println("Employee Name : "+empName+"<br>");
		pw.println("Employee Id   : "+empId+"<br>");
		pw.println("Employee Salary : "+empSal+"<br>");
		pw.println("Employee Expt : "+empExp+"<br>");
	}
}
