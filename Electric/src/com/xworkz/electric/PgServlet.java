package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = "/pg",loadOnStartup = 9)
@MultipartConfig(fileSizeThreshold = 1024*1024, maxFileSize = 1024*1024*10, maxRequestSize = 1024*1024*50)

public class PgServlet extends GenericServlet {

    public PgServlet(){
        System.out.println("PgServlet created..");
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
        String pgType = servletRequest.getParameter("pgType");
        String sharingType = servletRequest.getParameter("sharingType");
        String monthlyRent = servletRequest.getParameter("monthlyRent");

        System.out.println("pgName : "+pgName+"ownerName : "+ownerName+"phoneNumber : "+phoneNumber+"email : "+email+"address : "+address+"area : "+area+"city : "+city+"pgType : "+pgType+"sharingType : "+sharingType+"monthlyRent : "+monthlyRent);


        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        Collection<Part>fileParts= httpServletRequest.getParts().stream().filter(part -> "pg".equals(part.getName()) && part.getSize()>=0).toList();
       if (fileParts==null || fileParts.isEmpty()){
           servletResponse.getWriter().println("the file is invalid");
           return;
       }
       for(Part filePart:fileParts) {
           String contentType = filePart.getContentType();
           Path fileName = Paths.get(filePart.getSubmittedFileName()).getFileName();
           boolean validateFile = "jpg/jpeg/png/pdf/exe".equalsIgnoreCase(contentType) && (fileName.endsWith(".jpg") || (fileName.endsWith(".jpeg") || (fileName.endsWith(".png") || (fileName.endsWith(".exe") || (fileName.endsWith(".pdf"))))));
           if (validateFile) {
               try(InputStream input=filePart.getInputStream()) {

                   System.out.println("file information..");
                   Files.copy(input, Paths.get("E:/demo/" + fileName));
                   // filePart.write("E:/resumes/" + fileName);
                   servletResponse.getWriter().println("file saved in successfully... " + fileName);
               }
           } else {
               servletResponse.getWriter().println("the file type not match");
           }
       }
       }
    }

