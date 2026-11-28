package com.forward;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

// getRequestDispatcher("/error") connects HERE
@WebServlet("/error")
public class ErrorServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
                        throws ServletException, IOException {

        System.out.println("ErrorServlet : started");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // get error from LoginServlet
        String error = (String) request.getAttribute("error");

        out.println("<html><body>");
        out.println("<h2>Login Failed!</h2>");
        out.println("<p style='color:red;'>" + error + "</p>");
        out.println("<a href='index.html'>Try Again</a>");
        out.println("</body></html>");
    }
}
