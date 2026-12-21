package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/person", loadOnStartup = 1)

public class PersonInfoServlet extends GenericServlet {

    public PersonInfoServlet(){
        System.out.println("PersonInfo created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String firstName=servletRequest.getParameter("First Name");
        String lastName=servletRequest.getParameter("last Name");
        String email=servletRequest.getParameter("email");
        String mobileNumber=servletRequest.getParameter("mobile Number");
        String comments=servletRequest.getParameter("Comments");


        System.out.println("firstName : "+firstName+"lastName : "+lastName+"email : "+email+"mobileNumber : "+mobileNumber+"comments : "+comments);
    }
}
