package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.security.GeneralSecurityException;

@WebServlet(urlPatterns = "/hotel",loadOnStartup = 4)
public class HotelServlet extends GenericServlet {

    public HotelServlet(){
        System.out.println("HotelServlet created : ");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String hotelId =servletRequest.getParameter("hotelId");

        int id=Integer.parseInt(hotelId);
        String hotelName =servletRequest.getParameter("hotelName");
        String hotelCity =servletRequest.getParameter("hotelCity");
        String hotelArea =servletRequest.getParameter("hotelArea");
        String hotelType =servletRequest.getParameter("hotelType");
        String hotelFloor =servletRequest.getParameter("hotelFloor");
        String hotelRooms =servletRequest.getParameter("hotelRoomsSize");
            String hotelCapacity =servletRequest.getParameter("hotelCapacity");
        String hotelRating =servletRequest.getParameter("hotelRating");
        String hotelReview =servletRequest.getParameter("hotelReview");
            String roomType = servletRequest.getParameter("roomType");
        String contactNumber =servletRequest.getParameter("contactNumber");
        String noOfRooms =servletRequest.getParameter("noOfRooms");
        String starRating =servletRequest.getParameter("starRating");
        String pricePerNight =servletRequest.getParameter("PricePerNight");

        System.out.println("hotelId : "+hotelId+", "+"hotelName : "+hotelName+", " +"hotelCity : "+hotelCity+", "+"hotelArea : "+hotelArea+", "+"hotelType : "+hotelType+", "+"hotelFloor : "+hotelFloor + ", " +"hotelRoomsSize : "+hotelRooms+ ", "+ "hotelCapacity : "+hotelCapacity +", " +"hotelRating : "+hotelRating +", " +"hotelReview : "+hotelReview +", " +"roomType : "+roomType + ", " +"contactNumber : "+contactNumber +", " +"noOfRooms : "+noOfRooms +", " +"starRating : " + ", "+"pricePerNight : "+pricePerNight );

    }
}
