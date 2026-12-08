package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns = "/tv",loadOnStartup = 2)
public class TvServlet extends HttpServlet {

    public TvServlet(){
        System.out.println("tvServlet created ...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in tvServlet..");

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        System.out.println("id : "+httpServletRequest.getParameter("id"));
        System.out.println("name : "+httpServletRequest.getParameter("name"));
        System.out.println("location : "+httpServletRequest.getParameter("location"));
        System.out.println("tv_price : "+httpServletRequest.getParameter("tvprice"));
        System.out.println("display : "+httpServletRequest.getParameter("display"));
        System.out.println("weight : "+httpServletRequest.getParameter("weight"));
        System.out.println("screenType: "+httpServletRequest.getParameter("screentype"));
        System.out.println("width : "+httpServletRequest.getParameter("width"));

        System.out.println("brand : "+httpServletRequest.getHeader("brand"));
        System.out.println("origin : "+httpServletRequest.getHeader("origin"));


    }
}
