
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

@WebServlet(urlPatterns = "/feedback", loadOnStartup = 1)
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class CustomerFeedbackServlet extends GenericServlet {

    private static final Path UPLOAD_DIRECTORY =
            Paths.get("D:\\Downloads");

    public CustomerFeedbackServlet() {
        System.out.println("CustomerFeedbackServlet created...");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        HttpServletRequest request =
                (HttpServletRequest) servletRequest;

        servletResponse.setContentType("text/html");
        servletResponse.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String city = request.getParameter("city");
        String age = request.getParameter("age");
        String visitDate = request.getParameter("visitDate");
        String orderId = request.getParameter("orderId");
        String productName = request.getParameter("productName");
        String rating = request.getParameter("rating");

        String[] likes = request.getParameterValues("likes");

        String recommend = request.getParameter("recommend");
        String buyAgain = request.getParameter("buyAgain");
        String favoriteFeature = request.getParameter("favoriteFeature");
        String suggestions = request.getParameter("suggestions");
        String comments = request.getParameter("comments");

        String uploadedFileName = "No attachment uploaded";

        // FILE UPLOAD
        Part filePart = request.getPart("attachment");

        if (filePart != null && filePart.getSize() > 0) {

            String submittedFileName =
                    Paths.get(filePart.getSubmittedFileName())
                            .getFileName().toString();

            String fileExtension = "";

            int dotIndex = submittedFileName.lastIndexOf('.');

            if (dotIndex >= 0) {
                fileExtension =
                        submittedFileName.substring(dotIndex).toLowerCase();
            }

            // Validate file extension
            if (!fileExtension.matches("\\.(jpeg|jpg|txt|pdf|docx)")) {

                servletResponse.getWriter().println(
                        "<h3>Invalid file type. Please upload JPEG, JPG, TXT, PDF or DOCX.</h3>"
                );
                return;
            }

            Files.createDirectories(UPLOAD_DIRECTORY);

            String uniqueFileName =
                    UUID.randomUUID() + fileExtension;

            Path destination =
                    UPLOAD_DIRECTORY.resolve(uniqueFileName);

            try (InputStream inputStream = filePart.getInputStream()) {

                Files.copy(
                        inputStream,
                        destination,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

            uploadedFileName = uniqueFileName;

            System.out.println("File uploaded: " + uniqueFileName);
            System.out.println("File location: " + destination);
        }

        // BOOTSTRAP RESPONSE
        var writer = servletResponse.getWriter();

        writer.println("""
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport"
                          content="width=device-width, initial-scale=1.0">

                    <title>Feedback Submitted</title>

                    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
                          rel="stylesheet">
                </head>

                <body class="bg-light">

                <div class="container py-5">

                    <div class="card shadow-lg border-0 mx-auto"
                         style="max-width: 750px;">

                        <div class="card-header bg-success text-white text-center p-4">
                            <h2>Feedback Submitted Successfully!</h2>
                            <p class="mb-0">Thank you for sharing your experience.</p>
                        </div>

                        <div class="card-body p-4">

                            <h4 class="text-primary mb-3">
                                Customer Information
                            </h4>

                            <table class="table table-bordered">
                """);

        printRow(writer, "Full Name", fullName);
        printRow(writer, "Email", email);
        printRow(writer, "Phone Number", phoneNumber);
        printRow(writer, "City", city);
        printRow(writer, "Age", age);
        printRow(writer, "Visit Date", visitDate);
        printRow(writer, "Order ID", orderId);
        printRow(writer, "Product Name", productName);
        printRow(writer, "Rating", rating);

        writer.println("""
                            </table>

                            <h4 class="text-primary mt-4">
                                Customer Experience
                            </h4>

                            <table class="table table-bordered">
                """);

        StringBuilder likesText = new StringBuilder();

        if (likes != null) {
            for (String like : likes) {
                if (likesText.length() > 0) {
                    likesText.append(", ");
                }
                likesText.append(like);
            }
        }

        printRow(writer, "What did you like?", likesText.toString());
        printRow(writer, "Recommend Us", recommend);
        printRow(writer, "Buy Again", buyAgain);
        printRow(writer, "Favorite Feature", favoriteFeature);
        printRow(writer, "Suggestions", suggestions);
        printRow(writer, "Additional Comments", comments);
        printRow(writer, "Uploaded File", uploadedFileName);

        writer.println("""
                            </table>

                            <div class="text-center mt-4">
                                <a href="javascript:history.back()"
                                   class="btn btn-primary">
                                    Back to Feedback Form
                                </a>
                            </div>

                        </div>

                        <div class="card-footer text-center text-muted">
                            Customer Feedback Management
                        </div>

                    </div>
                </div>

                </body>
                </html>
                """);
    }

    private void printRow(java.io.PrintWriter writer,
                          String label,
                          String value) {

        writer.println("<tr>");
        writer.println("<th class='table-light'>" +
                escapeHtml(label) + "</th>");
        writer.println("<td>" +
                escapeHtml(value) + "</td>");
        writer.println("</tr>");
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
