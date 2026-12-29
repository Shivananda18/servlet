package com.xworkz.plug.servlet;

import com.xworkz.plug.dto.GhostLogDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/ghostLog", loadOnStartup = 1)
public class GhostLogServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {

        String locationName = req.getParameter("location_name");
        String emfReadingStr = req.getParameter("emf_reading");
        String coldSpotDetected = req.getParameter("cold_spot_detected");
        String[] activitiesArray = req.getParameterValues("activity_types");

        double emfReading = Double.parseDouble(emfReadingStr);

        String activityTypes = (activitiesArray != null)
                ? String.join(", ", activitiesArray)
                : "None";

        GhostLogDto ghostLogDto = new GhostLogDto();

        ghostLogDto.setLocationName(locationName);
        ghostLogDto.setEmfReading(emfReading);
        ghostLogDto.setColdSpotDetected(coldSpotDetected);
        ghostLogDto.setActivityTypes(activityTypes);

        Service service = new ServiceImpl();
        service.saveGhostLog(ghostLogDto);

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Investigation Log Confirmation</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #09090f, #172033, #312044);");
        out.println("min-height: 100vh;");
        out.println("font-family: Arial, sans-serif;");
        out.println("}");

        out.println(".result-card {");
        out.println("max-width: 650px;");
        out.println("margin: 60px auto;");
        out.println("background: #171b2b;");
        out.println("color: white;");
        out.println("border: 1px solid #6366f1;");
        out.println("border-radius: 18px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".result-header {");
        out.println("background: linear-gradient(135deg, #1e3a8a, #6d28d9);");
        out.println("padding: 30px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".result-header i {");
        out.println("font-size: 45px;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #252d42;");
        out.println("padding: 15px;");
        out.println("border-radius: 8px;");
        out.println("margin-bottom: 12px;");
        out.println("}");

        out.println(".detail-label {");
        out.println("color: #a5b4fc;");
        out.println("font-weight: bold;");
        out.println("}");

        out.println(".home-btn {");
        out.println("background: linear-gradient(135deg, #2563eb, #7c3aed);");
        out.println("color: white;");
        out.println("border: none;");
        out.println("padding: 12px 30px;");
        out.println("border-radius: 8px;");
        out.println("font-weight: bold;");
        out.println("text-decoration: none;");
        out.println("display: inline-block;");
        out.println("}");

        out.println(".home-btn:hover {");
        out.println("background: #4338ca;");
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
        out.println("<h2 class='mt-3 fw-bold'>Investigation Logged Successfully!</h2>");
        out.println("<p class='mb-0'>The paranormal investigation record has been submitted.</p>");
        out.println("</div>");

        // Investigation Details
        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h4 class='text-center mb-4' style='color:#a5b4fc;'>");
        out.println("<i class='bi bi-clipboard-data me-2'></i>Investigation Summary");
        out.println("</h4>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Location Name</span>");
        out.println("<h5 class='mt-2 mb-0'>" + ghostLogDto.getLocationName() + "</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>EMF Reading</span>");
        out.println("<h5 class='mt-2 mb-0'>" + ghostLogDto.getEmfReading() + " mG</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Cold Spot Detected</span>");
        out.println("<h5 class='mt-2 mb-0'>" + ghostLogDto.getColdSpotDetected() + "</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Activity Types</span>");
        out.println("<h5 class='mt-2 mb-0'>" + ghostLogDto.getActivityTypes() + "</h5>");
        out.println("</div>");

        // Back Button
        out.println("<div class='text-center mt-4'>");

        out.println("<a href='ghost-log.html' class='home-btn'>");
        out.println("<i class='bi bi-arrow-left-circle me-2'></i>");
        out.println("Log Another Investigation");
        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("<div class='card-footer text-center py-3' style='background:#101525;color:#a1a1aa;'>");
        out.println("<i class='bi bi-shield-check me-1'></i>");
        out.println("Paranormal Investigation Registry System");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}