package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/shipping",loadOnStartup = 4)
public class ShippingInfoServlet extends GenericServlet {

    public ShippingInfoServlet(){
        System.out.println("ShippingInfo created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String fullName = servletRequest.getParameter("fullName");
        String mobile = servletRequest.getParameter("mobile");
        String alternateMobile = servletRequest.getParameter("alternateMobile");
        String email = servletRequest.getParameter("email");
        String street = servletRequest.getParameter("street");
        String buildingName = servletRequest.getParameter("buildingName");
        String area = servletRequest.getParameter("area");
        String landmark = servletRequest.getParameter("landmark");
        String city = servletRequest.getParameter("city");
        String district = servletRequest.getParameter("district");
        String state = servletRequest.getParameter("state");
        String pinCode = servletRequest.getParameter("pinCode");
        String addressType = servletRequest.getParameter("addressType");
        String deliveryInstructions = servletRequest.getParameter("deliveryInstructions");
        String defaultAddress = servletRequest.getParameter("defaultAddress");


        System.out.println("fullName : " + fullName + ", mobile : " + mobile + ", alternateMobile : " + alternateMobile
                + ", email : " + email + ", street : " + street + ", buildingName : " + buildingName
                + ", area : " + area + ", landmark : " + landmark + ", city : " + city
                + ", district : " + district + ", state : " + state + ", pinCode : " + pinCode
                + ", addressType : " + addressType + ", deliveryInstructions : " + deliveryInstructions
                + ", defaultAddress : " + defaultAddress);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Shipping address saved successfully for " + fullName + "!</h3>");

    }
}
