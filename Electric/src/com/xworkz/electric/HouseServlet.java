package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;


@WebServlet(urlPatterns = "/house",loadOnStartup =8)
@MultipartConfig(
        fileSizeThreshold = 1024*1024,
        maxFileSize = 1024*1024*5,
        maxRequestSize = 1024*1024*50
)
public class HouseServlet extends GenericServlet {

public HouseServlet(){
    System.out.println("HouseServlet created...");
}
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {


        String houseName = servletRequest.getParameter("houseName");
        String housePrice = servletRequest.getParameter("housePrice");
        String noOfBedRooms = servletRequest.getParameter("noOfBedRooms");
        String bathRooms = servletRequest.getParameter("bathRooms");
        String areaSqft = servletRequest.getParameter("areaSqft");
        String location = servletRequest.getParameter("location");
        String hasParking = servletRequest.getParameter("hasParking");

        System.out.println("houseName : " + houseName + "housePrice : " + housePrice + "noOfBedRooms : " + noOfBedRooms + "bathRooms : " + bathRooms + "areaSqft : " + areaSqft + "location : " + location + "hasParking : " + hasParking);

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("house");//retrieve the part from form data

        if (filePart == null || filePart.getSize() <= 0) { //validation
            servletResponse.getWriter().println("no file uploaded");//response to client
return;
        }
       String contentType= filePart.getContentType();//get the content type ex:png,jpg,word,pdf
        System.out.println("contentType : "+contentType);

       Path  fileName=Paths.get(filePart.getSubmittedFileName()).getFileName();
     boolean  validateFileName="aplication/pdf".equalsIgnoreCase(contentType) && (fileName.endsWith(".pdf") || (fileName.endsWith(".pdf")));

     if(validateFileName){
         servletResponse.getWriter().println("file or image valid  is valid");

         filePart.write("E:/demo/"+fileName);  //intended to save the uploaded file inside E drive
         servletResponse.getWriter().println("file is processed or saved"+fileName); //response to client
     }
    }

}
