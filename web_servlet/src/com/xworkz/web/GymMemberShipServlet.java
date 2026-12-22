package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@WebServlet(urlPatterns = "/gym",loadOnStartup = 10)
public class GymMemberShipServlet extends GenericServlet {


    public GymMemberShipServlet(){
        System.out.println("GymMemberShip created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("idProof");

        Path fileName = Paths.get(filePart.getSubmittedFileName()).getFileName();
        String contentType = filePart.getContentType();

        if (filePart == null && filePart.getSize() <= 0) {
            servletResponse.getWriter().println("invalid file");
            return;
        } else {
            boolean validateFile = "jpeg/txt/pdf/docx".equalsIgnoreCase(contentType) || (fileName.endsWith(".jpeg") || (fileName.endsWith(".txt") || (fileName.endsWith(".pdf") || (fileName.endsWith(".docx")))));
            if (validateFile) {

                try (InputStream inputStream = filePart.getInputStream()) {
                    Files.copy(inputStream, Paths.get("D:\\Downloads" + fileName));

                }
                    String memberName = servletRequest.getParameter("memberName");
                    String age = servletRequest.getParameter("age");
                    String gender = servletRequest.getParameter("gender");
                    String mobile = servletRequest.getParameter("mobile");
                    String email = servletRequest.getParameter("email");
                    String city = servletRequest.getParameter("city");
                    String height = servletRequest.getParameter("height");
                    String weight = servletRequest.getParameter("weight");
                    String fitnessGoal = servletRequest.getParameter("fitnessGoal");
                    String plan = servletRequest.getParameter("plan");
                    String batch = servletRequest.getParameter("batch");
                    String startDate = servletRequest.getParameter("startDate");
                    String emergencyContact = servletRequest.getParameter("emergencyContact");
                    String medicalConditions = servletRequest.getParameter("medicalConditions");
                    String personalTrainer = servletRequest.getParameter("personalTrainer");

                    System.out.println("memberName : " + memberName + ", age : " + age + ", gender : " + gender
                            + ", mobile : " + mobile + ", email : " + email + ", city : " + city
                            + ", height : " + height + ", weight : " + weight + ", fitnessGoal : " + fitnessGoal
                            + ", plan : " + plan + ", batch : " + batch + ", startDate : " + startDate
                            + ", emergencyContact : " + emergencyContact + ", medicalConditions : " + medicalConditions
                            + ", personalTrainer : " + personalTrainer);


                servletResponse.setContentType("text/html");
                servletResponse.getWriter().println("<h3>Registration successful for " + memberName + "!</h3>");

            }else {
                servletResponse.getWriter().println("invalid file type");
            }
        }
        }
    }

