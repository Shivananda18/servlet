package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns ="/feedback")
public class CustomerFeedbackServlet extends GenericServlet {


    public CustomerFeedbackServlet(){
        System.out.println("CustomerFeedback created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String fullName = servletRequest.getParameter("fullName");
        String email = servletRequest.getParameter("email");
        String phoneNumber = servletRequest.getParameter("phoneNumber");
        String city = servletRequest.getParameter("city");
        String age = servletRequest.getParameter("age");
        String visitDate = servletRequest.getParameter("visitDate");
        String orderId = servletRequest.getParameter("orderId");
        String productName = servletRequest.getParameter("productName");
        String rating = servletRequest.getParameter("rating");
        String likes = servletRequest.getParameter("likes");
        String recommend = servletRequest.getParameter("recommend");
        String buyAgain = servletRequest.getParameter("buyAgain");
        String favoriteFeature = servletRequest.getParameter("favoriteFeature");
        String suggestions = servletRequest.getParameter("suggestions");
        String comments = servletRequest.getParameter("comments");


        System.out.println("fullName : " + fullName + ", email : " + email + ", phoneNumber : " + phoneNumber
                + ", city : " + city + ", age : " + age + ", visitDate : " + visitDate
                + ", orderId : " + orderId + ", productName : " + productName + ", rating : " + rating
                + ", likes : " + likes+ ", recommend : " + recommend
                + ", buyAgain : " + buyAgain + ", favoriteFeature : " + favoriteFeature
                + ", suggestions : " + suggestions + ", comments : " + comments);

    }
}
