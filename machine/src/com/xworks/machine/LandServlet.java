package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;

@WebServlet(urlPatterns = "/land",loadOnStartup = 5)
public class LandServlet extends GenericServlet {

    public LandServlet(){
        System.out.println("land Servlet created...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in Land Servlet..");

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        System.out.println("landType :"+httpServletRequest.getParameter("landType"));
        System.out.println("distinct :"+httpServletRequest.getParameter("distinct"));
        System.out.println("taluk :"+httpServletRequest.getParameter("taluk"));
        System.out.println("hobli : "+httpServletRequest.getParameter("hobli"));
        System.out.println("village : "+httpServletRequest.getParameter("village"));
        System.out.println("ownerName : "+httpServletRequest.getParameter("ownerName"));
        System.out.println("landNumber : "+httpServletRequest.getParameter("landNumber"));


        String owner=httpServletRequest.getHeader("owner");
        String price=httpServletRequest.getHeader("Price");
        System.out.println("owner : "+owner+"price : "+price);
    }
}
