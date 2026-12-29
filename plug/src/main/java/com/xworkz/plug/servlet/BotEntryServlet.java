
package com.xworkz.plug.servlet;

import com.xworkz.plug.dto.BotEntryDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/BotEntry", loadOnStartup = 1)
public class BotEntryServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        String botName = req.getParameter("bot_name");
        String builderTeam = req.getParameter("builder_team");
        String weightClass = req.getParameter("weight_class");
        String primaryWeapon = req.getParameter("primary_weapon");
        String entryFeeStr = req.getParameter("entry_fee_paid");

        if (botName == null || botName.trim().isEmpty()
                || builderTeam == null || builderTeam.trim().isEmpty()
                || weightClass == null || primaryWeapon == null
                || primaryWeapon.trim().isEmpty()
                || entryFeeStr == null || entryFeeStr.trim().isEmpty()) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.println("<h3>All fields are required!</h3>");

            return;
        }

        double entryFeePaid;

        try {

            entryFeePaid = Double.parseDouble(entryFeeStr);

        } catch (NumberFormatException e) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.println("<h3>Entry fee must be a valid decimal number!</h3>");

            return;
        }

        if (entryFeePaid <= 0) {

            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.println("<h3>Entry fee must be greater than 0!</h3>");

            return;
        }

        BotEntryDto botEntryDto = new BotEntryDto();

        botEntryDto.setBotName(botName.trim());
        botEntryDto.setBuilderTeam(builderTeam.trim());
        botEntryDto.setWeightClass(weightClass);
        botEntryDto.setPrimaryWeapon(primaryWeapon);
        botEntryDto.setEntryFeePaid(entryFeePaid);

        Service service = new ServiceImpl();

        service.saveBotEntry(botEntryDto);

        // Bootstrap Response

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");

        out.println("<title>Robot Registration Successful</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #111827, #450a0a, #7f1d1d);");
        out.println("min-height: 100vh;");
        out.println("font-family: 'Segoe UI', Arial, sans-serif;");
        out.println("}");

        out.println(".result-card {");
        out.println("max-width: 700px;");
        out.println("margin: 55px auto;");
        out.println("border: none;");
        out.println("border-radius: 20px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".result-header {");
        out.println("background: linear-gradient(135deg, #7f1d1d, #b91c1c, #450a0a);");
        out.println("color: white;");
        out.println("padding: 40px 20px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".robot-icon {");
        out.println("font-size: 70px;");
        out.println("color: #facc15;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #fff7ed;");
        out.println("padding: 16px;");
        out.println("border-radius: 10px;");
        out.println("margin-bottom: 15px;");
        out.println("border-left: 4px solid #dc2626;");
        out.println("}");

        out.println(".detail-label {");
        out.println("font-size: 12px;");
        out.println("font-weight: bold;");
        out.println("color: #9a3412;");
        out.println("text-transform: uppercase;");
        out.println("}");

        out.println(".detail-value {");
        out.println("font-size: 17px;");
        out.println("font-weight: 600;");
        out.println("color: #1e293b;");
        out.println("}");

        out.println(".fee-box {");
        out.println("background: #fef3c7;");
        out.println("border-radius: 12px;");
        out.println("padding: 20px;");
        out.println("text-align: center;");
        out.println("margin-top: 20px;");
        out.println("}");

        out.println(".fee-value {");
        out.println("font-size: 30px;");
        out.println("font-weight: 800;");
        out.println("color: #991b1b;");
        out.println("}");

        out.println(".arena-btn {");
        out.println("background: linear-gradient(135deg, #dc2626, #991b1b);");
        out.println("color: white;");
        out.println("padding: 13px 35px;");
        out.println("border-radius: 10px;");
        out.println("text-decoration: none;");
        out.println("font-weight: bold;");
        out.println("display: inline-block;");
        out.println("}");

        out.println(".arena-btn:hover {");
        out.println("background: #7f1d1d;");
        out.println("color: white;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<div class='card shadow-lg result-card'>");

        // Header

        out.println("<div class='result-header'>");

        out.println("<div class='robot-icon'>");

        out.println("<i class='bi bi-robot'></i>");

        out.println("</div>");

        out.println("<h2 class='fw-bold mt-3'>ROBOT REGISTERED!</h2>");

        out.println("<p class='mb-0'>Your combat machine has entered the arena.</p>");

        out.println("</div>");

        // Registration Details

        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h4 class='text-danger fw-bold mb-4'>");

        out.println("<i class='bi bi-clipboard-check me-2'></i>");

        out.println("Registration Details");

        out.println("</h4>");

        // Bot Name

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Bot Name</div>");

        out.println("<div class='detail-value'>"
                + botEntryDto.getBotName()
                + "</div>");

        out.println("</div>");

        // Builder Team

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Builder Team</div>");

        out.println("<div class='detail-value'>"
                + botEntryDto.getBuilderTeam()
                + "</div>");

        out.println("</div>");

        // Weight Class

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Weight Class</div>");

        out.println("<div class='detail-value'>"
                + botEntryDto.getWeightClass()
                + "</div>");

        out.println("</div>");

        // Primary Weapon

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Primary Weapon</div>");

        out.println("<div class='detail-value'>"
                + botEntryDto.getPrimaryWeapon()
                + "</div>");

        out.println("</div>");

        // Entry Fee

        out.println("<div class='fee-box'>");

        out.println("<h6 class='text-secondary fw-bold'>ENTRY FEE PAID</h6>");

        out.println("<div class='fee-value'>₹"
                + String.format("%.2f", botEntryDto.getEntryFeePaid())
                + "</div>");

        out.println("<span class='badge bg-success mt-2'>");

        out.println("<i class='bi bi-check-circle-fill me-1'></i>");

        out.println("Registration Confirmed");

        out.println("</span>");

        out.println("</div>");

        // Success Message

        out.println("<div class='alert alert-success text-center mt-4'>");

        out.println("<i class='bi bi-check-circle-fill me-2'></i>");

        out.println("<strong>Your robot entry has been saved successfully!</strong>");

        out.println("</div>");

        // Navigation

        out.println("<div class='text-center mt-4'>");

        out.println("<a href='bot-entry.html' class='arena-btn'>");

        out.println("<i class='bi bi-robot me-2'></i>");

        out.println("Register Another Bot");

        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        // Footer

        out.println("<div class='card-footer text-center text-muted py-3'>");

        out.println("<i class='bi bi-lightning-charge-fill me-1'></i>");

        out.println("Underground Robot Wars Registry System");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }
}
