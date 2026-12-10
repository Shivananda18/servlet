package com.xworkz.plumber;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class LogServlet extends GenericServlet {

public LogServlet(){
    System.out.println("log servlet created...");
}
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in logServlet...");


        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        System.out.println("id : "+httpServletRequest.getParameter("id"));
        System.out.println("user Name : "+httpServletRequest.getParameter("userName"));
        System.out.println("email : "+httpServletRequest.getParameter("email"));
        System.out.println("password : "+httpServletRequest.getParameter("password"));

    }
}
