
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
import java.io.PrintWriter;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
@MultipartConfig
public class VehicleRegistrationServlet extends GenericServlet {

    public VehicleRegistrationServlet() {
        System.out.println("VehicleRegistration servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest,
                        ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside VehicleRegistration servlet");

        HttpServletRequest request =
                (HttpServletRequest) servletRequest;

        servletResponse.setContentType("text/html;charset=UTF-8");

        String ownerName = request.getParameter("ownerName");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");
        String vehicleNumber = request.getParameter("vehicleNumber");
        String make = request.getParameter("make");
        String model = request.getParameter("model");
        String vehicleType = request.getParameter("vehicleType");
        String fuelType = request.getParameter("fuelType");
        String year = request.getParameter("year");
        String purchaseDate = request.getParameter("purchaseDate");
        String engineNumber = request.getParameter("engineNumber");
        String chassisNumber = request.getParameter("chassisNumber");
        String insuranceExpiry = request.getParameter("insuranceExpiry");
        String notes = request.getParameter("notes");

        System.out.println("Owner Name: " + ownerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobile);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Make: " + make);
        System.out.println("Vehicle Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Manufacturing Year: " + year);
        System.out.println("Purchase Date: " + purchaseDate);
        System.out.println("Engine Number: " + engineNumber);
        System.out.println("Chassis Number: " + chassisNumber);
        System.out.println("Insurance Expiry: " + insuranceExpiry);
        System.out.println("Additional Notes: " + notes);

        String uploadedFileName = "No document uploaded";

        Part filePart = request.getPart("file");

        if (filePart != null && filePart.getSize() > 0) {

            String fileName = Paths.get(
                    filePart.getSubmittedFileName()
            ).getFileName().toString();

            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg")
                    || lower.endsWith(".txt")
                    || lower.endsWith(".jpg")
                    || lower.endsWith(".pdf")
                    || lower.endsWith(".docx"))) {

                servletResponse.getWriter().println(
                        "Invalid file! Only JPEG, TXT, PDF, and DOCX allowed."
                );
                return;
            }

            File uploadDir = new File("D:\\Downloads");

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            filePart.write(
                    uploadDir.getAbsolutePath()
                            + File.separator + fileName
            );

            uploadedFileName = fileName;

            System.out.println("Uploaded File: " + fileName);
        }

        PrintWriter out = servletResponse.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Registration Successful</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css' rel='stylesheet'>");

        out.println("<style>");
        out.println("body { background: linear-gradient(135deg,#e0f2fe,#eef2ff,#f0fdf4); min-height:100vh; font-family:Arial,sans-serif; }");
        out.println(".success-icon { width:85px;height:85px;background:#d1fae5;color:#059669;border-radius:50%;display:flex;align-items:center;justify-content:center;font-size:45px;margin:auto; }");
        out.println(".main-card { border:0;border-radius:20px;overflow:hidden; }");
        out.println(".header-section { background:linear-gradient(120deg,#0d6efd,#6610f2);color:white;padding:30px; }");
        out.println(".detail-box { background:#f8fafc;border:1px solid #e2e8f0;border-radius:12px;padding:15px;height:100%; }");
        out.println(".detail-label { color:#64748b;font-size:12px;text-transform:uppercase;font-weight:bold; }");
        out.println(".detail-value { color:#1e293b;font-weight:600;overflow-wrap:anywhere; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container py-5'>");
        out.println("<div class='row justify-content-center'>");
        out.println("<div class='col-lg-9 col-xl-8'>");

        out.println("<div class='card shadow-lg main-card'>");

        out.println("<div class='header-section text-center'>");
        out.println("<div class='success-icon mb-3'><i class='bi bi-check-lg'></i></div>");
        out.println("<h2 class='fw-bold'>Registration Successful!</h2>");
        out.println("<p class='mb-0'>Your vehicle registration details have been submitted.</p>");
        out.println("</div>");

        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h5 class='fw-bold mb-4'><i class='bi bi-car-front-fill text-primary'></i> Vehicle Registration Details</h5>");

        out.println("<div class='row g-3'>");

        printDetail(out, "Owner Name", ownerName);
        printDetail(out, "Email Address", email);
        printDetail(out, "Mobile Number", mobile);
        printDetail(out, "Vehicle Number", vehicleNumber);
        printDetail(out, "Vehicle Make", make);
        printDetail(out, "Vehicle Model", model);
        printDetail(out, "Vehicle Type", vehicleType);
        printDetail(out, "Fuel Type", fuelType);
        printDetail(out, "Manufacturing Year", year);
        printDetail(out, "Purchase Date", purchaseDate);
        printDetail(out, "Engine Number", engineNumber);
        printDetail(out, "Chassis Number", chassisNumber);
        printDetail(out, "Insurance Expiry", insuranceExpiry);
        printDetail(out, "Uploaded Document", uploadedFileName);
        printDetail(out, "Additional Notes", notes);

        out.println("</div>");

        out.println("<div class='alert alert-success mt-4 mb-4'>");
        out.println("<i class='bi bi-shield-check me-2'></i>");
        out.println("<strong>Thank you!</strong> Your registration information was received successfully.");
        out.println("</div>");

        out.println("<div class='d-flex flex-wrap justify-content-center gap-3'>");

        out.println("<a href='javascript:history.back()' class='btn btn-primary px-4 py-2'>");
        out.println("<i class='bi bi-plus-circle me-2'></i>Register Another Vehicle</a>");

        out.println("<a href='index.html' class='btn btn-outline-secondary px-4 py-2'>");
        out.println("<i class='bi bi-house me-2'></i>Home</a>");

        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("<p class='text-center text-secondary mt-4'>Vehicle Registration Portal &copy; 2026</p>");

        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private void printDetail(PrintWriter out,
                             String label,
                             String value) {

        out.println("<div class='col-md-6'>");
        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>"
                + escapeHtml(label) + "</div>");

        out.println("<div class='detail-value mt-1'>"
                + escapeHtml(value) + "</div>");

        out.println("</div>");
        out.println("</div>");
    }

    private String escapeHtml(String value) {

        if (value == null || value.trim().isEmpty()) {
            return "Not provided";
        }

        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}
