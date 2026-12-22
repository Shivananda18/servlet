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
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/person", loadOnStartup = 1)

public class ContactInfoServlet extends GenericServlet {

    public ContactInfoServlet(){
        System.out.println("PersonInfo created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("document");

        if (filePart==null && filePart.getSize()==0){
         servletResponse.getWriter().println("invalid file");
        return;
        }else {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String contentType = filePart.getContentType();

           boolean validateFile="jpeg/txt/pdf/docx".equalsIgnoreCase(contentType) && (fileName.endsWith(".jpeg") || (fileName.equals(".txt") || (fileName.endsWith(".pdf")|| (fileName.endsWith(".docx")))));
           if (validateFile){
               try(InputStream input=filePart.getInputStream()) {

                   System.out.println("file information..");
                   Files.copy(input, Paths.get("D:\\Downloads" + fileName));
                   // filePart.write("E:/resumes/" + fileName);
                   servletResponse.getWriter().println("file saved in successfully... " + fileName);

                   String firstName=servletRequest.getParameter("First Name");
                   String lastName=servletRequest.getParameter("last Name");
                   String email=servletRequest.getParameter("email");
                   String mobileNumber=servletRequest.getParameter("mobile Number");
                   String comments=servletRequest.getParameter("Comments");


                   System.out.println("firstName : "+firstName+"lastName : "+lastName+"email : "+email+"mobileNumber : "+mobileNumber+"comments : "+comments);
               }
           }else {
               servletResponse.getWriter().println("the file content type not match");
           }
        }
        }
    }

