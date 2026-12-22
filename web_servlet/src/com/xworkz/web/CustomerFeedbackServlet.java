package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@WebServlet(urlPatterns ="/feedback")
public class CustomerFeedbackServlet extends GenericServlet {


    public CustomerFeedbackServlet(){
        System.out.println("CustomerFeedback created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {


        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        Part filePart=httpServletRequest.getPart("attachment");

        Path fileName =Paths.get(filePart.getSubmittedFileName()).getFileName();
        String contentType=filePart.getContentType();

        if (filePart==null && filePart.getSize()<=0){
            servletResponse.getWriter().println("invalid file");
            return;
        }else {
          boolean validateFile="jpeg/txt/pdf/docx".equalsIgnoreCase(contentType) || (fileName.endsWith(".jpeg") || (fileName.endsWith(".txt") || (fileName.endsWith(".pdf") || (fileName.endsWith(".docx")))));
          if (validateFile){

              try(InputStream inputStream=filePart.getInputStream()) {
                  Files.copy(inputStream,Paths.get("D:\\Downloads" + fileName));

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
          }else {
              servletResponse.getWriter().println("file type not matching");
              servletResponse.getWriter().println("file name :"+fileName);
              servletResponse.getWriter().println("file content type :"+contentType);
          }
        }
    }
}
