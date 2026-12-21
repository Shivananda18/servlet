package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/pg",loadOnStartup = 3)
public class PgListingServlet extends GenericServlet {

    public PgListingServlet(){
        System.out.println("PgListing created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String pgName = servletRequest.getParameter("pgName");
        String ownerName = servletRequest.getParameter("ownerName");
        String phoneNumber = servletRequest.getParameter("phoneNumber");
        String email = servletRequest.getParameter("email");
        String address = servletRequest.getParameter("address");
        String area = servletRequest.getParameter("area");
        String city = servletRequest.getParameter("city");
        String pinCode = servletRequest.getParameter("pincode");
        String pgType = servletRequest.getParameter("pgType");
        String sharingType = servletRequest.getParameter("sharingType");
        String monthlyRent = servletRequest.getParameter("monthlyRent");
        String securityDeposit = servletRequest.getParameter("securityDeposit");
        String foodIncluded = servletRequest.getParameter("foodIncluded");
        String availableBeds = servletRequest.getParameter("availableBeds");
        String amenities = servletRequest.getParameter("amenities");


        System.out.println("pgName : " + pgName + ", ownerName : " + ownerName + ", phoneNumber : " + phoneNumber
                + ", email : " + email + ", address : " + address + ", area : " + area + ", city : " + city
                + ", pincode : " + pinCode + ", pgType : " + pgType + ", sharingType : " + sharingType
                + ", monthlyRent : " + monthlyRent + ", securityDeposit : " + securityDeposit
                + ", foodIncluded : " + foodIncluded + ", availableBeds : " + availableBeds
                + ", amenities : " + amenities);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>PG details saved successfully for " + pgName + "!</h3>");

    }
}
