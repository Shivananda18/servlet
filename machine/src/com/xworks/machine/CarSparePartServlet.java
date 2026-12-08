package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns ="/carSpareParts",loadOnStartup =7)
public class CarSparePartServlet extends GenericServlet {

    public  CarSparePartServlet(){
        System.out.println("CarSparePartServlet created...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service in CarSparePartServlet...");


        HttpServletRequest  httpServletRequest=(HttpServletRequest) servletRequest;
        System.out.println("no of vehicle : "+httpServletRequest.getParameter("vehicle"));
        System.out.println("no of tire : "+httpServletRequest.getParameter("tire"));
        System.out.println("no of sideMirror : "+httpServletRequest.getParameter("sideMirror"));
        System.out.println("no of headLight : "+httpServletRequest.getParameter("headLight   "));
        System.out.println("no of side door"+httpServletRequest.getParameter("door"));
        System.out.println("no of seat : "+httpServletRequest.getParameter("seat"));
        System.out.println("no of gears : "+httpServletRequest.getParameter("gear"));
        System.out.println("no of indicator : "+httpServletRequest.getParameter("indicator"));

        System.out.println("vehicle_name : "+httpServletRequest.getHeader("vehicle_name"));
        System.out.println("speed : "+httpServletRequest.getHeader("speed"));
    }
}
