package com.xworkz.plug.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;

import com.xworkz.plug.dto.UfoSightingDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = "/Sighting", loadOnStartup = 1)
public class UfoSightingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

        String witnessAlias = req.getParameter("witness_alias");
        String coordinatesOrCity = req.getParameter("coordinates_or_city");
        String craftShape = req.getParameter("craft_shape");
        String sightingTimeStr = req.getParameter("sighting_time");
        String abductionParam = req.getParameter("abduction_attempted");

        LocalTime sightingTime = LocalTime.parse(sightingTimeStr);

        Boolean abductionAttempted = Boolean.parseBoolean(abductionParam);

        UfoSightingDto sightingDto = new UfoSightingDto();

        sightingDto.setWitnessAlias(witnessAlias);
        sightingDto.setCoordinatesOrCity(coordinatesOrCity);
        sightingDto.setCraftShape(craftShape);
        sightingDto.setSightingTime(sightingTime);
        sightingDto.setAbductionAttempted(abductionAttempted);

        Service service = new ServiceImpl();
        service.saveSighting(sightingDto);

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>UFO Sighting Confirmation</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #07111f, #102b46, #241344);");
        out.println("min-height: 100vh;");
        out.println("font-family: Arial, sans-serif;");
        out.println("}");

        out.println(".result-card {");
        out.println("max-width: 650px;");
        out.println("margin: 60px auto;");
        out.println("background: #111c2e;");
        out.println("color: white;");
        out.println("border: 1px solid #38bdf8;");
        out.println("border-radius: 18px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".result-header {");
        out.println("background: linear-gradient(135deg, #0369a1, #6d28d9);");
        out.println("padding: 30px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".result-header i {");
        out.println("font-size: 45px;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #1e293b;");
        out.println("padding: 15px;");
        out.println("border-radius: 8px;");
        out.println("margin-bottom: 12px;");
        out.println("}");

        out.println(".detail-label {");
        out.println("color: #7dd3fc;");
        out.println("font-weight: bold;");
        out.println("}");

        out.println(".home-btn {");
        out.println("background: linear-gradient(135deg, #0284c7, #7c3aed);");
        out.println("color: white;");
        out.println("border: none;");
        out.println("padding: 12px 30px;");
        out.println("border-radius: 8px;");
        out.println("font-weight: bold;");
        out.println("text-decoration: none;");
        out.println("display: inline-block;");
        out.println("}");

        out.println(".home-btn:hover {");
        out.println("background: #0369a1;");
        out.println("color: white;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");
        out.println("<div class='card result-card shadow-lg'>");

        // Success Header
        out.println("<div class='result-header'>");

        out.println("<i class='bi bi-check-circle-fill'></i>");

        out.println("<h2 class='mt-3 fw-bold'>UFO Sighting Logged Successfully!</h2>");

        out.println("<p class='mb-0'>Your unexplained aerial phenomenon report has been recorded.</p>");

        out.println("</div>");

        // Sighting Details
        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h4 class='text-center mb-4' style='color:#7dd3fc;'>");

        out.println("<i class='bi bi-stars me-2'></i>Sighting Report Summary");

        out.println("</h4>");

        out.println("<div class='detail-box'>");

        out.println("<span class='detail-label'>Witness Alias</span>");

        out.println("<h5 class='mt-2 mb-0'>" + sightingDto.getWitnessAlias() + "</h5>");

        out.println("</div>");

        out.println("<div class='detail-box'>");

        out.println("<span class='detail-label'>Location</span>");

        out.println("<h5 class='mt-2 mb-0'>" + sightingDto.getCoordinatesOrCity() + "</h5>");

        out.println("</div>");

        out.println("<div class='detail-box'>");

        out.println("<span class='detail-label'>Craft Shape</span>");

        out.println("<h5 class='mt-2 mb-0'>" + sightingDto.getCraftShape() + "</h5>");

        out.println("</div>");

        out.println("<div class='detail-box'>");

        out.println("<span class='detail-label'>Sighting Time</span>");

        out.println("<h5 class='mt-2 mb-0'>" + sightingDto.getSightingTime() + "</h5>");

        out.println("</div>");

        out.println("<div class='detail-box'>");

        out.println("<span class='detail-label'>Abduction Attempted</span>");

        out.println("<h5 class='mt-2 mb-0'>" + sightingDto.getAbductionAttempted() + "</h5>");

        out.println("</div>");

        // Back Button
        out.println("<div class='text-center mt-4'>");

        out.println("<a href='ufo-sighting.html' class='home-btn'>");

        out.println("<i class='bi bi-arrow-left-circle me-2'></i>");

        out.println("Report Another Sighting");

        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("<div class='card-footer text-center py-3' style='background:#0b1422;color:#94a3b8;'>");

        out.println("<i class='bi bi-shield-check me-1'></i>");

        out.println("Alien / UFO Sighting Registry System");

        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}