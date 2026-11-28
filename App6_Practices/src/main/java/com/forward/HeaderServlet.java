package com.forward;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

// header.include connects HERE
@WebServlet("/header")
public class HeaderServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
                        throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        // simple header — included at top of dashboard
        out.println("<h1>--- HEADER ---</h1>");
        out.println("<p>MyApp | Dashboard</p>");
        out.println("<hr/>");
    }
}