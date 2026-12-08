package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns ="/paint",loadOnStartup =10)
public class PaintServlet extends GenericServlet {

    public PaintServlet(){
        System.out.println("paint Servlet created..");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("service in PaintServlet..");

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;

        System.out.println("inspectionDate : "+httpServletRequest.getParameter("inspectionDate"));
        System.out.println("site location : "+httpServletRequest.getParameter("site location"));

        System.out.println("Asian Paints Product Line : "+httpServletRequest.getParameter("Asian Paints Product Line"));
        System.out.println("Shade Name : "+httpServletRequest.getParameter("Shade Name"));

        System.out.println("Shade Code : "+httpServletRequest.getParameter("Shade Code"));
        System.out.println("Batch No : "+httpServletRequest.getParameter("Batch No"));

        System.out.println("Site Engineer Name: "+httpServletRequest.getParameter("Site Engineer Name"));
        System.out.println("Mfg Date : "+httpServletRequest.getParameter("Mfg Date"));
    }
}
