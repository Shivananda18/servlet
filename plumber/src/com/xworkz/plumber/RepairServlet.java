package com.xworkz.plumber;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class RepairServlet extends GenericServlet {

    public RepairServlet(){
        System.out.println("created Repair Servlet...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("service in Repair Servlet....");

        System.out.println("servlet parameters");
        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        String id=httpServletRequest.getParameter("id");
        System.out.println("id : "+id);
        String issue=httpServletRequest.getParameter("issue");
        System.out.println("issue"+issue);
        java.lang.String feedback =httpServletRequest.getParameter("feedback");
        System.out.println("feedback : "+feedback);


    }
}
