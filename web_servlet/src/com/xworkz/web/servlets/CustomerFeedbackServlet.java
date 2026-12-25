
package com.xworkz.web.servlets;

import com.xworkz.web.dto.CustomerFeedBackDto;
import com.xworkz.web.service.Service;
import com.xworkz.web.service.impl.ServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

import java.awt.print.Book;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;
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

        String phoneNumber1 = request.getParameter("phoneNumber");
        long phoneNumber=Long.parseLong(phoneNumber1);

        String city = request.getParameter("city");
        String age1= request.getParameter("age");
        int age=Integer.parseInt(age1);

        String visitDate= request.getParameter("visitDate");


        String orderId1= request.getParameter("orderId");
        int orderId=Integer.parseInt(orderId1);

        String productName = request.getParameter("productName");
        String rating1 = request.getParameter("rating");
        float rating=Float.parseFloat(rating1);

        String[] likes = request.getParameterValues("likes");

        String recommend1 = request.getParameter("recommend");
        boolean recommend=Boolean.parseBoolean(recommend1);

        String buyAgain1= request.getParameter("buyAgain");
        boolean buyAgain=Boolean.parseBoolean(buyAgain1);

        String favoriteFeature = request.getParameter("favoriteFeature");
        String suggestions = request.getParameter("suggestions");
        String comments = request.getParameter("comments");

        String uploadedFileName = "No attachment uploaded";

        // FILE UPLOAD
        Part filePart = request.getPart("attachment");

        if (filePart != null && filePart.getSize() > 0) {

            String fileName =Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

           String contentType= filePart.getContentType();


         boolean   validateFile  ="jpeg/txt/pdf/docx/jpg".equalsIgnoreCase(contentType) || (fileName.endsWith(".jpeg") || (fileName.endsWith(".txt") || (fileName.endsWith(".pdf") || (fileName.endsWith(".docx") || (fileName.endsWith(".jpg"))))));
            if (validateFile) {
                filePart.write("D:/Downloads/"+fileName);
                System.out.println("file saved..");
            }else {
                servletResponse.getWriter().println( "<h3>Invalid file type. Please upload JPEG, JPG, TXT, PDF or DOCX.</h3>");
                return;
            }
            String originalFileName= fileName;

            CustomerFeedBackDto customerFeedBackDto=new CustomerFeedBackDto();
            customerFeedBackDto.setFullName(fullName);
            customerFeedBackDto.setEmail(email);
            customerFeedBackDto.setPhoneNumber(phoneNumber);
            customerFeedBackDto.setCity(city);
            customerFeedBackDto.setAge(age);
            customerFeedBackDto.setVisitDate(visitDate);
            customerFeedBackDto.setOrderId(orderId);
            customerFeedBackDto.setProductName(productName);
            customerFeedBackDto.setRating(rating);
            customerFeedBackDto.setLikes(likes);
            customerFeedBackDto.setRecommended(recommend);
            customerFeedBackDto.setBuyAgain(buyAgain);
            customerFeedBackDto.setFavoriteFeature(favoriteFeature);
            customerFeedBackDto.setSuggestions(suggestions);
            customerFeedBackDto.setComments(comments);
            customerFeedBackDto.setFile(originalFileName);

            Service service=new ServiceImpl();
            service.saveFeedBack(customerFeedBackDto);

        }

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
        printRow(writer, "Phone Number", phoneNumber1);
        printRow(writer, "City", city);
        printRow(writer, "Age", age1);
        printRow(writer, "Visit Date", visitDate);
        printRow(writer, "Order ID", orderId1);
        printRow(writer, "Product Name", productName);
        printRow(writer, "Rating", rating1);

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
        printRow(writer, "Recommend Us", recommend1);
        printRow(writer, "Buy Again", buyAgain1);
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

    private void printRow(java.io.PrintWriter writer,String label,String value) {

        writer.println("<tr>");
        writer.println("<th class='table-light'>" +escapeHtml(label) + "</th>");
        writer.println("<td>" + escapeHtml(value) + "</td>");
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
