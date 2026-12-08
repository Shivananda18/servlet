package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns ="/factory",loadOnStartup =6)
public class FactoryServlet extends GenericServlet {

    public FactoryServlet(){
        System.out.println("created factory servlet...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in Factory servlet...");

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        String name=httpServletRequest.getParameter("name");
        String type=httpServletRequest.getParameter("type");
        String regNo=httpServletRequest.getParameter("regNo");
        String location=httpServletRequest.getParameter("location");
        String distinct=httpServletRequest.getParameter("distinct");
        String village=httpServletRequest.getParameter("village");
        String emp=httpServletRequest.getParameter("   noOfEmployee");
        String minsalry=httpServletRequest.getParameter("minsalry");

        System.out.println("name : "+name+"type : "+type+"regNo"+regNo+"location :"+location+"distinct : "+distinct+"village :"+village+"noofemp :"+emp+"minSalary "+minsalry);

       String header= httpServletRequest.getHeader("name");
        System.out.println("name : "+header);
       String parameter= httpServletRequest.getParameter("origin");
        System.out.println("origin : "+parameter);


    }
}
