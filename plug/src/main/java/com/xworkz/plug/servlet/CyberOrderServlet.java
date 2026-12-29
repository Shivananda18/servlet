package com.xworkz.plug.servlet;

import com.xworkz.plug.dto.CyberOrderDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/CyberOrder", loadOnStartup = 1)
public class CyberOrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String runnerHandle = req.getParameter("runner_handle");
        String implantName = req.getParameter("implant_name");
        String humanityCostStr = req.getParameter("humanity_cost");
        String cryptoCreditsStr = req.getParameter("crypto_credits");

        int humanityCost = Integer.parseInt(humanityCostStr);
        double cryptoCredits = Double.parseDouble(cryptoCreditsStr);

        CyberOrderDto cyberOrder = new CyberOrderDto();

        cyberOrder.setRunnerHandle(runnerHandle);
        cyberOrder.setImplantName(implantName);
        cyberOrder.setHumanityCost(humanityCost);
        cyberOrder.setCryptoCredits(cryptoCredits);

        Service service = new ServiceImpl();
        service.saveCyberOrder(cyberOrder);

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Cyberware Order Confirmation</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #09090f, #17102b, #25113a);");
        out.println("min-height: 100vh;");
        out.println("font-family: Arial, sans-serif;");
        out.println("}");

        out.println(".result-card {");
        out.println("max-width: 650px;");
        out.println("margin: 70px auto;");
        out.println("background: #171724;");
        out.println("color: white;");
        out.println("border: 1px solid #9333ea;");
        out.println("border-radius: 18px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".result-header {");
        out.println("background: linear-gradient(135deg, #7e22ce, #db2777);");
        out.println("padding: 30px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".result-header i {");
        out.println("font-size: 45px;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #252538;");
        out.println("padding: 15px;");
        out.println("border-radius: 8px;");
        out.println("margin-bottom: 12px;");
        out.println("}");

        out.println(".detail-label {");
        out.println("color: #e879f9;");
        out.println("font-weight: bold;");
        out.println("}");

        out.println(".home-btn {");
        out.println("background: linear-gradient(135deg, #9333ea, #db2777);");
        out.println("color: white;");
        out.println("border: none;");
        out.println("padding: 12px 30px;");
        out.println("border-radius: 8px;");
        out.println("font-weight: bold;");
        out.println("text-decoration: none;");
        out.println("display: inline-block;");
        out.println("}");

        out.println(".home-btn:hover {");
        out.println("background: #a21caf;");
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
        out.println("<h2 class='mt-3 fw-bold'>Cyberware Order Placed!</h2>");
        out.println("<p class='mb-0'>Your encrypted requisition has been received successfully.</p>");
        out.println("</div>");

        // Order Details
        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<h4 class='text-center mb-4' style='color:#e879f9;'>");
        out.println("<i class='bi bi-cpu-fill me-2'></i>Order Summary");
        out.println("</h4>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Runner Handle</span>");
        out.println("<h5 class='mt-2 mb-0'>" + cyberOrder.getRunnerHandle() + "</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Implant Name</span>");
        out.println("<h5 class='mt-2 mb-0'>" + cyberOrder.getImplantName() + "</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Humanity Cost</span>");
        out.println("<h5 class='mt-2 mb-0'>" + cyberOrder.getHumanityCost() + "</h5>");
        out.println("</div>");

        out.println("<div class='detail-box'>");
        out.println("<span class='detail-label'>Crypto Credits</span>");
        out.println("<h5 class='mt-2 mb-0'>");
        out.println(String.format("%.2f Eddies", cyberOrder.getCryptoCredits()));
        out.println("</h5>");
        out.println("</div>");

        // Back Button
        out.println("<div class='text-center mt-4'>");
        out.println("<a href='cyber-order.html' class='home-btn'>");
        out.println("<i class='bi bi-arrow-left-circle me-2'></i>");
        out.println("Place Another Order");
        out.println("</a>");
        out.println("</div>");

        out.println("</div>");

        out.println("<div class='card-footer text-center py-3' style='background:#11111d;color:#a1a1aa;'>");
        out.println("<i class='bi bi-lightning-charge-fill me-1'></i>");
        out.println("Black-Market Cyberware Exchange System");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}