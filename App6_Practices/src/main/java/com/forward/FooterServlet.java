package com.forward;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

// footer.include connects HERE
@WebServlet("/footer")
public class FooterServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
                        throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        // simple footer — included at bottom of dashboard
        out.println("<hr/>");
        out.println("<p>--- FOOTER ---</p>");
        out.println("<p>Copyright 2024 MyApp</p>");
    }
}
