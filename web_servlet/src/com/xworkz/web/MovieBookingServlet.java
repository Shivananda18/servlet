package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/booking")
public class MovieBookingServlet extends GenericServlet {

    public MovieBookingServlet(){
        System.out.println("MovieBooking created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {


        String customerName = servletRequest.getParameter("customerName");
        String mobile = servletRequest.getParameter("mobile");
        String email = servletRequest.getParameter("email");
        String city = servletRequest.getParameter("city");
        String theatreName = servletRequest.getParameter("theatreName");
        String movieName = servletRequest.getParameter("movieName");
        String language = servletRequest.getParameter("language");
        String format = servletRequest.getParameter("format");
        String showDate = servletRequest.getParameter("showDate");
        String showTime = servletRequest.getParameter("showTime");
        String seatCategory = servletRequest.getParameter("seatCategory");
        String seatCount = servletRequest.getParameter("seatCount");
        String seatNumbers = servletRequest.getParameter("seatNumbers");
        String paymentMode = servletRequest.getParameter("paymentMode");
        String addSnacks = servletRequest.getParameter("addSnacks");


        System.out.println("customerName : " + customerName + ", mobile : " + mobile + ", email : " + email
                + ", city : " + city + ", theatreName : " + theatreName + ", movieName : " + movieName
                + ", language : " + language + ", format : " + format + ", showDate : " + showDate
                + ", showTime : " + showTime + ", seatCategory : " + seatCategory + ", seatCount : " + seatCount
                + ", seatNumbers : " + seatNumbers + ", paymentMode : " + paymentMode
                + ", addSnacks : " + addSnacks);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Tickets booked successfully for " + movieName + "!</h3>");

    }
}
