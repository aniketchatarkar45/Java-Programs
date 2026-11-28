package com.forward;

import java.io.IOException;
import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

// action="login" connects HERE
@WebServlet("/login")
public class LoginServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request,
                        ServletResponse response)
                        throws ServletException, IOException {

        // get form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        System.out.println("LoginServlet : checking credentials");

        if (username.equals("admin") && password.equals("1234")) {

            // ✅ correct — set data and forward to dashboard
            request.setAttribute("username", username);

            System.out.println("LoginServlet : correct → forwarding to dashboard");

            // FORWARD to DashboardServlet
            RequestDispatcher rd = request
                                    .getRequestDispatcher("/dashboard");
            rd.forward(request, response);

        } else {

            // ❌ wrong — set error and forward to error page
            request.setAttribute("error", "Wrong username or password!");

            System.out.println("LoginServlet : wrong → forwarding to error");

            // FORWARD to ErrorServlet
            RequestDispatcher rd = request
                                    .getRequestDispatcher("/error");
            rd.forward(request, response);
        }
    }
}