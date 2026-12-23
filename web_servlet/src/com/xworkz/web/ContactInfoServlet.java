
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
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@WebServlet(urlPatterns = "/person", loadOnStartup = 1)

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024)

public class ContactInfoServlet extends GenericServlet {

    private static final Path UPLOAD_DIRECTORY =Paths.get("D:\\Downloads");

    public ContactInfoServlet() {
        System.out.println("PersonInfo created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)throws ServletException, IOException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;

        servletResponse.setContentType("text/html");
        servletResponse.setCharacterEncoding("UTF-8");


        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String dob = request.getParameter("dob");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        String occupation = request.getParameter("occupation");
        String qualification = request.getParameter("qualification");
        String bloodGroup = request.getParameter("bloodGroup");
        String comments = request.getParameter("comments");


        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Email: " + email);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pincode: " + pincode);
        System.out.println("Occupation: " + occupation);
        System.out.println("Qualification: " + qualification);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Comments: " + comments);


        Part filePart = request.getPart("document");

        if (filePart == null || filePart.getSize() == 0) {

            servletResponse.getWriter().println("Invalid file");
            return;
        }

        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        String lowerName = fileName.toLowerCase();

        String fileExtension = "";

        int dotIndex = lowerName.lastIndexOf('.');

        if (dotIndex >= 0) {
            fileExtension = lowerName.substring(dotIndex);
        }

        boolean validExtension =fileExtension.matches("\\.(jpeg|jpg|txt|pdf|docx)");

        String contentType = filePart.getContentType();

        boolean validContentType = "image/jpeg".equalsIgnoreCase(contentType)
                        || "text/plain".equalsIgnoreCase(contentType)
                        || "application/pdf".equalsIgnoreCase(contentType)
                        || "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                        .equalsIgnoreCase(contentType);

        if (validExtension && validContentType) {

            Files.createDirectories(UPLOAD_DIRECTORY); // Create directory if it does not exist

            String uniqueFileName = UUID.randomUUID() + fileExtension;  // Generate unique filename

            Path destination =UPLOAD_DIRECTORY.resolve(uniqueFileName);

            servletResponse.getWriter().println( "<!DOCTYPE html>" +
                            "<html lang='en'>" +
                            "<head>" +
                            "<meta charset='UTF-8'>" +
                            "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                            "<title>Submission Successful</title>" +

                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +

                            "</head>" +

                            "<body class='bg-light'>" +

                            "<div class='container mt-5'>" +

                            "<div class='card shadow-lg border-0'>" +

                            "<div class='card-header bg-success text-white text-center'>" +
                            "<h3>Personal Information Submitted Successfully!</h3>" +
                            "</div>" +

                            "<div class='card-body p-4'>" +

                            "<div class='alert alert-success text-center'>" +
                            "Your information has been submitted successfully." +
                            "</div>" +

                            "<h5 class='text-primary mb-3'>Personal Details</h5>" +

                            "<table class='table table-bordered table-striped'>" +

                            "<tr><th>First Name</th><td>" + escapeHtml(firstName) + "</td></tr>" +
                            "<tr><th>Last Name</th><td>" + escapeHtml(lastName) + "</td></tr>" +
                            "<tr><th>Date of Birth</th><td>" + escapeHtml(dob) + "</td></tr>" +
                            "<tr><th>Age</th><td>" + escapeHtml(age) + "</td></tr>" +
                            "<tr><th>Gender</th><td>" + escapeHtml(gender) + "</td></tr>" +
                            "<tr><th>Email</th><td>" + escapeHtml(email) + "</td></tr>" +
                            "<tr><th>Mobile Number</th><td>" + escapeHtml(mobileNumber) + "</td></tr>" +
                            "<tr><th>Address</th><td>" + escapeHtml(address) + "</td></tr>" +
                            "<tr><th>City</th><td>" + escapeHtml(city) + "</td></tr>" +
                            "<tr><th>State</th><td>" + escapeHtml(state) + "</td></tr>" +
                            "<tr><th>Pincode</th><td>" + escapeHtml(pincode) + "</td></tr>" +
                            "<tr><th>Occupation</th><td>" + escapeHtml(occupation) + "</td></tr>" +
                            "<tr><th>Qualification</th><td>" + escapeHtml(qualification) + "</td></tr>" +
                            "<tr><th>Blood Group</th><td>" + escapeHtml(bloodGroup) + "</td></tr>" +
                            "<tr><th>Comments</th><td>" + escapeHtml(comments) + "</td></tr>" +

                            "</table>" +

                            "<div class='alert alert-info'>" +
                            "<strong>Uploaded File:</strong> " + escapeHtml(uniqueFileName) +
                            "</div>" +

                            "<div class='text-center'>" +
                            "<a href='javascript:history.back()' class='btn btn-primary'>Go Back</a>" +
                            "</div>" +

                            "</div>" +
                            "</div>" +
                            "</div>" +

                            "</body>" +
                            "</html>"
            );
            try (InputStream input = filePart.getInputStream()) {

                Files.copy(input, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            System.out.println("File uploaded successfully");
            System.out.println("File Name: " + uniqueFileName);
            System.out.println("File Location: " + destination);

            servletResponse.getWriter().println( "<h2>Personal Information Submitted Successfully!</h2>");

            servletResponse.getWriter().println("<p>Welcome " + escapeHtml(firstName) + "</p>");

            servletResponse.getWriter().println("<p>File uploaded successfully: "+ escapeHtml(uniqueFileName) + "</p>");

        } else {
            servletResponse.getWriter().println("<h2>Invalid file type!</h2>");

            servletResponse.getWriter().println("<p>Allowed files: JPEG, JPG, TXT, PDF, DOCX</p>");
        }
    }

    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
