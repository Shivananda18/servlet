package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/gym", loadOnStartup = 10)
@MultipartConfig
public class GymMemberShipServlet extends GenericServlet {

    public GymMemberShipServlet() {
        System.out.println("GymMemberShipServlet created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Service inside GymMemberShipServlet");

        System.out.println("Member Name: " + servletRequest.getParameter("memberName"));
        System.out.println("Age: " + servletRequest.getParameter("age"));
        System.out.println("Gender: " + servletRequest.getParameter("gender"));
        System.out.println("Mobile: " + servletRequest.getParameter("mobile"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("City: " + servletRequest.getParameter("city"));
        System.out.println("Height: " + servletRequest.getParameter("height"));
        System.out.println("Weight: " + servletRequest.getParameter("weight"));
        System.out.println("Fitness Goal: " + servletRequest.getParameter("fitnessGoal"));
        System.out.println("Plan: " + servletRequest.getParameter("plan"));
        System.out.println("Batch: " + servletRequest.getParameter("batch"));
        System.out.println("Start Date: " + servletRequest.getParameter("startDate"));
        System.out.println("Emergency Contact: " + servletRequest.getParameter("emergencyContact"));
        System.out.println("Medical Conditions: " + servletRequest.getParameter("medicalConditions"));
        System.out.println("Personal Trainer: " + servletRequest.getParameter("personalTrainer"));


        HttpServletRequest httpServletRequest =(HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("idProof");

        if (filePart != null && filePart.getSize() > 0) {

            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg") || lower.endsWith(".jpg") || lower.endsWith(".txt")|| lower.endsWith(".pdf")|| lower.endsWith(".docx"))) {

                servletResponse.getWriter().println( "Invalid file! Only JPEG, JPG, TXT, PDF and DOCX allowed.");
                return;
            }

            // Create upload directory
            File upldir = new File("E:\\demo\\GymUploads");

            if (!upldir.exists()) {
                upldir.mkdirs();
            }

            // Save uploaded file
            filePart.write( upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);

        } else {
            servletResponse.getWriter().println("Please upload your ID proof.");
            return;
        }

        // Successful Response
        servletResponse.setContentType("text/html");
        servletResponse.setCharacterEncoding("UTF-8");

        servletResponse.getWriter().println( "<html>" +
                        "<head>" +
                        "<title>Gym Registration</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:550px'>" +
                        "<div class='card-body text-center p-5'>" +

                        "<h2 class='text-success'>Registration Successful!</h2>" +
                        "<p class='mt-3'>Welcome, "
                        + servletRequest.getParameter("memberName") + "!</p>" +

                        "<p>Your gym membership details have been submitted successfully.</p>" +

                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"  );

    }
}