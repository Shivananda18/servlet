package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/shipping",loadOnStartup = 4)
public class ShippingInfoServlet extends HttpServlet {

    public ShippingInfoServlet(){
        System.out.println("ShippingInfo created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest=(HttpServletRequest)servletRequest;

        Part filePart=httpServletRequest.getPart("");
        String fileName=Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        String contentType=filePart.getContentType();

        if (filePart==null && filePart.getSize()<=0){
            servletResponse.getWriter().println("invalid file name");
            return;
        }else {
           boolean validateFile="jpeg/jpg/txt/pdf/doxc".equalsIgnoreCase(contentType) || (fileName.equals(".jpeg") || (fileName.endsWith(".jpg") || (fileName.endsWith(".txt") || (fileName.endsWith(".pdf")|| (fileName.endsWith(".docx")))))) ;
           if (validateFile){
               try(InputStream input=filePart.getInputStream()) {
                   Files.copy(input,Paths.get("D:\\Downloads").getFileName());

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
                   servletResponse.getWriter().println("<h3>Shipping address saved successfully for " + fileName + "!</h3>");
               }
           }else {
               servletResponse.getWriter().println("file type miss match");
           }
        }
    }
}
