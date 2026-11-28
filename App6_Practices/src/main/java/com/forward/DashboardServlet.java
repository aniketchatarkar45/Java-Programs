package com.forward;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

// getRequestDispatcher("/dashboard") connects HERE
@WebServlet("/dashboard")
public class DashboardServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
                        throws ServletException, IOException {

        System.out.println("DashboardServlet : started");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = (String) request.getAttribute("username");

        out.println("<html><body>");

        // ✅ INCLUDE HeaderServlet at top
        System.out.println("DashboardServlet : including header");
        RequestDispatcher header = request
                                    .getRequestDispatcher("/header");
        header.include(request, response);

        // Dashboard own content
        out.println("<h2>Welcome " + username + "!</h2>");
        out.println("<p>You are now on the Dashboard.</p>");
        out.println("<p>Login was successful!</p>");
        out.println("<hr/>");

        // ✅ INCLUDE FooterServlet at bottom
        System.out.println("DashboardServlet : including footer");
        RequestDispatcher footer = request
                                    .getRequestDispatcher("/footer");
        footer.include(request, response);

        out.println("<br/>");
        out.println("<a href='index.html'>Logout</a>");

        out.println("</body></html>");

        System.out.println("DashboardServlet : done");
    }
}