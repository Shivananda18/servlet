package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/hotelBooking",loadOnStartup = 7)
public class HotelBookingServlet extends GenericServlet {

    public HotelBookingServlet(){
        System.out.println("HotelBooking created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String guestName = servletRequest.getParameter("guestName");
        String mobile = servletRequest.getParameter("mobile");
        String email = servletRequest.getParameter("email");
        String city = servletRequest.getParameter("city");
        String idProofNumber = servletRequest.getParameter("idProofNumber");
        String checkIn = servletRequest.getParameter("checkIn");
        String checkOut = servletRequest.getParameter("checkOut");
        String roomType = servletRequest.getParameter("roomType");
        String bedType = servletRequest.getParameter("bedType");
        String numRooms = servletRequest.getParameter("numRooms");
        String guests = servletRequest.getParameter("guests");
        String acPreference = servletRequest.getParameter("acPreference");
        String breakfast = servletRequest.getParameter("breakfast");
        String arrivalTime = servletRequest.getParameter("arrivalTime");
        String specialRequests = servletRequest.getParameter("specialRequests");



        System.out.println("guestName : " + guestName + ", mobile : " + mobile + ", email : " + email
                + ", city : " + city + ", idProofNumber : " + idProofNumber + ", checkIn : " + checkIn
                + ", checkOut : " + checkOut + ", roomType : " + roomType + ", bedType : " + bedType
                + ", numRooms : " + numRooms + ", guests : " + guests + ", acPreference : " + acPreference
                + ", breakfast : " + breakfast + ", arrivalTime : " + arrivalTime
                + ", specialRequests : " + specialRequests);

        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Room reserved successfully for " + guestName + "!</h3>");

    }
}
