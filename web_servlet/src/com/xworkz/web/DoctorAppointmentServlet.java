package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/book-appointment",loadOnStartup = 9)
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5L * 1024 * 1024,
        maxRequestSize = 25L * 1024 * 102)
public class DoctorAppointmentServlet extends GenericServlet {

    public DoctorAppointmentServlet(){
        System.out.println("DoctorAppointment created...");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("medicalReport");

        Path fileName = Paths.get(filePart.getSubmittedFileName()).getFileName();
        String contentType = filePart.getContentType();

        if (filePart == null && filePart.getSize() <= 0) {
            servletResponse.getWriter().println("invalid file");
            return;
        } else {
            boolean validateFile = "jpeg/txt/pdf/docx/jpg".equalsIgnoreCase(contentType) || (fileName.endsWith(".jpeg") || (fileName.endsWith(".txt") || (fileName.endsWith(".pdf") || (fileName.endsWith(".docx") || (fileName.endsWith(".jpg"))))));
            if (validateFile) {

                try (InputStream inputStream = filePart.getInputStream()) {
                    Files.copy(inputStream, Paths.get("D:\\Downloads\\"+fileName));
                }
        String patientName = servletRequest.getParameter("patientName");
        String age = servletRequest.getParameter("age");
        String gender = servletRequest.getParameter("gender");
        String phoneNumber = servletRequest.getParameter("phoneNumber");
        String email = servletRequest.getParameter("email");
        String city = servletRequest.getParameter("city");
        String bloodGroup = servletRequest.getParameter("bloodGroup");
        String department = servletRequest.getParameter("department");
        String doctorName = servletRequest.getParameter("doctorName");
        String appointmentSlot = servletRequest.getParameter("appointmentSlot");
        String visitType = servletRequest.getParameter("visitType");
        String consultationMode = servletRequest.getParameter("consultationMode");
        String allergies = servletRequest.getParameter("allergies");
        String insuranceId = servletRequest.getParameter("insuranceId");
        String symptoms = servletRequest.getParameter("symptoms");


        System.out.println("patientName : " + patientName + ", age : " + age + ", gender : " + gender
                + ", phoneNumber : " + phoneNumber + ", email : " + email + ", city : " + city
                + ", bloodGroup : " + bloodGroup + ", department : " + department + ", doctorName : " + doctorName
                + ", appointmentSlot : " + appointmentSlot + ", visitType : " + visitType
                + ", consultationMode : " + consultationMode + ", allergies : " + allergies
                + ", insuranceId : " + insuranceId + ", symptoms : " + symptoms);

        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Appointment booked successfully for " + patientName + "!</h3>");

    }else {
                servletResponse.getWriter().println("invalid file type..");
            }
            }
        }
}
