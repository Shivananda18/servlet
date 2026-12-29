
package com.xworkz.plug.servlet;

import com.xworkz.plug.dto.TimeCapsuleDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet(urlPatterns = "/capsule", loadOnStartup = 1)
public class TimeCapsuleServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String senderName = req.getParameter("sender_name");
        String recipientEmail = req.getParameter("recipient_email");
        String unlockDateStr = req.getParameter("unlock_date");
        String secretMessage = req.getParameter("secret_message");

        LocalDate unlockDate = LocalDate.parse(unlockDateStr);

        TimeCapsuleDto timeCapsuleDto = new TimeCapsuleDto();

        timeCapsuleDto.setSenderName(senderName);
        timeCapsuleDto.setRecipientEmail(recipientEmail);
        timeCapsuleDto.setUnlockDate(unlockDate);
        timeCapsuleDto.setSecretMessage(secretMessage);

        Service service = new ServiceImpl();
        service.saveTimeCapsule(timeCapsuleDto);

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Capsule Sealed Successfully</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #dbeafe, #ede9fe);");
        out.println("min-height: 100vh;");
        out.println("font-family: Arial, sans-serif;");
        out.println("}");

        out.println(".success-card {");
        out.println("max-width: 700px;");
        out.println("margin: 60px auto;");
        out.println("border: none;");
        out.println("border-radius: 20px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".success-header {");
        out.println("background: linear-gradient(135deg, #2563eb, #7c3aed);");
        out.println("color: white;");
        out.println("padding: 40px 20px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".success-icon {");
        out.println("font-size: 65px;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #f8fafc;");
        out.println("border-radius: 12px;");
        out.println("padding: 15px;");
        out.println("margin-bottom: 15px;");
        out.println("}");

        out.println(".detail-label {");
        out.println("color: #64748b;");
        out.println("font-size: 13px;");
        out.println("font-weight: bold;");
        out.println("text-transform: uppercase;");
        out.println("}");

        out.println(".detail-value {");
        out.println("color: #1e293b;");
        out.println("font-size: 16px;");
        out.println("font-weight: 600;");
        out.println("}");

        out.println(".home-btn {");
        out.println("background: linear-gradient(135deg, #2563eb, #7c3aed);");
        out.println("color: white;");
        out.println("padding: 12px 35px;");
        out.println("border-radius: 8px;");
        out.println("text-decoration: none;");
        out.println("font-weight: bold;");
        out.println("}");

        out.println(".home-btn:hover {");
        out.println("color: white;");
        out.println("background: #4338ca;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<div class='card shadow-lg success-card'>");

        // Success Header
        out.println("<div class='success-header'>");

        out.println("<div class='success-icon'>");
        out.println("&#128230;");
        out.println("</div>");

        out.println("<h2 class='fw-bold mt-3'>Time Capsule Sealed!</h2>");

        out.println("<p class='mb-0'>Your precious message has been saved successfully.</p>");

        out.println("</div>");

        // Capsule Details
        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h4 class='text-primary fw-bold mb-4'>Capsule Information</h4>");

        out.println("<div class='detail-box'>");
        out.println("<div class='detail-label'>Sender Name</div>");
        out.println("<div class='detail-value'></div>");
        out.println("<div class='detail-value'>" + senderName + "</div>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<div class='detail-label'>Recipient Email</div>");
        out.println("<div class='detail-value'>" + recipientEmail + "</div>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<div class='detail-label'>Unlock Date</div>");
        out.println("<div class='detail-value'>" + unlockDate + "</div>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<div class='detail-label'>Secret Message</div>");
        out.println("<div class='detail-value'>" + secretMessage + "</div>");
        out.println("</div>");

        out.println("<div class='alert alert-success text-center mt-4'>");
        out.println("<strong>Your memories are safely preserved for the future!</strong>");
        out.println("</div>");

        out.println("<div class='text-center mt-4'>");

        out.println("<a href='index.html' class='home-btn'>");
        out.println("Create Another Capsule");
        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("<div class='card-footer text-center text-muted py-3'>");
        out.println("Time Capsule Message Vault System");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

    }
}
