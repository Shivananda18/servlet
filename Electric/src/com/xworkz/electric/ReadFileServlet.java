package com.xworkz.electric;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/readFile",loadOnStartup = 6)
@MultipartConfig()
public class ReadFileServlet extends HttpServlet {

    public void doPost(HttpServletRequest request ,HttpServletResponse response)throws ServletException, IOException {

      Part readFile= request.getPart("file");

      if (readFile==null || readFile.getSize()==0){
          response.getWriter().write("invalid file");

      }
      String fileName=readFile.getSubmittedFileName();

      try(InputStream input=readFile.getInputStream()) {

          System.out.println("file information..");
          Files.copy(input, Paths.get("E:/demo/" + fileName));//set path to save the file in local

          String fileContentType = readFile.getContentType();
          System.out.println("fileContentType : " + fileContentType);//jpg //png,pdg,word

          InputStream inputStream = readFile.getInputStream();
          System.out.println("inputStream : " + inputStream);//

          Long size = readFile.getSize();
          System.out.println("size : " + size);//give it in bytes
      }
    }
}
