package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/street",loadOnStartup = 3)
public class StreetServlet extends GenericServlet {

    public StreetServlet(){
        System.out.println("StreetServlet created ...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String road= servletRequest.getParameter("roadNumber");
        String streetName=servletRequest.getParameter("streetName");
        String streetArea=servletRequest.getParameter("streetArea");
        String city=servletRequest.getParameter("city");
        String pinCode=servletRequest.getParameter("pinCode");

        System.out.println("road : "+road+"streetName : "+streetName+"streetArea : "+streetArea+"city : "+city+"pinCode : "+pinCode);
    }
}
