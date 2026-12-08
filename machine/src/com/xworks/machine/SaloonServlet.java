package com.xworks.machine;

import com.sun.xml.internal.ws.server.ServerRtException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Enumeration;


@WebServlet(urlPatterns ="/saloon",loadOnStartup =1)
public class SaloonServlet extends GenericServlet {

   public SaloonServlet(){
       System.out.println("created saloon in servlet..");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in servlet..");


        HttpServletRequest httpServlet=(HttpServletRequest) servletRequest;
        String method=httpServlet.getMethod();
        System.out.println("method name : "+method);

       Enumeration<String> headerNames= httpServlet.getHeaderNames();
        System.out.println("headerName : "+headerNames);

        StringBuffer url=httpServlet.getRequestURL();
        System.out.println("url : "+url);

        System.out.println("firstname : "+httpServlet.getParameter("firstname"));
        System.out.println("last Name : "+httpServlet.getParameter("lastname"));
        System.out.println("length : "+httpServlet.getParameter("length"));
        System.out.println("type : "+httpServlet.getParameter("type"));
        System.out.println("email : "+httpServlet.getParameter("email"));
        System.out.println("dob : "+httpServlet.getParameter("dob"));
        System.out.println("department : "+httpServlet.getParameter("department"));
        System.out.println("collage : "+httpServlet.getParameter("collage"));

        String header=httpServlet.getHeader("village");
        System.out.println("village : "+header);
        System.out.println("language : "+httpServlet.getHeaders("language"));

        System.out.println("parameter Names : "+servletRequest.getParameterNames());



    }
}
