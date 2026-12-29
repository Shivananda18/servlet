
package com.xworkz.plug.servlet;

import com.xworkz.plug.dto.ArcadeScoreDto;
import com.xworkz.plug.service.Service;
import com.xworkz.plug.service.ServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/score", loadOnStartup = 1)
public class ArcadeScoreServlet extends HttpServlet {

    public ArcadeScoreServlet() {
        System.out.println("ArcadeScoreServlet created..");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String playerInitials = req.getParameter("player_initials");
        String arcadeMachine = req.getParameter("arcade_machine");
        String finalScoreStr = req.getParameter("final_score");
        String coinsUsedStr = req.getParameter("coins_used");

        long finalScore = Long.parseLong(finalScoreStr);
        int coinsUsed = Integer.parseInt(coinsUsedStr);

        ArcadeScoreDto arcadeScoreDto = new ArcadeScoreDto();

        arcadeScoreDto.setPlayerInitials(playerInitials);
        arcadeScoreDto.setArcadeMachine(arcadeMachine);
        arcadeScoreDto.setFinalScore(finalScore);
        arcadeScoreDto.setCoinsUsed(coinsUsed);

        Service service = new ServiceImpl();
        service.saveScore(arcadeScoreDto);

        resp.setContentType("text/html;charset=UTF-8");

        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");

        out.println("<title>Arcade Score Recorded</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css'>");

        out.println("<style>");

        out.println("body {");
        out.println("background: linear-gradient(135deg, #0f172a, #312e81, #581c87);");
        out.println("min-height: 100vh;");
        out.println("font-family: 'Segoe UI', Arial, sans-serif;");
        out.println("}");

        out.println(".result-card {");
        out.println("max-width: 700px;");
        out.println("margin: 60px auto;");
        out.println("border: none;");
        out.println("border-radius: 20px;");
        out.println("overflow: hidden;");
        out.println("}");

        out.println(".result-header {");
        out.println("background: linear-gradient(135deg, #111827, #4c1d95);");
        out.println("color: white;");
        out.println("padding: 40px 20px;");
        out.println("text-align: center;");
        out.println("}");

        out.println(".trophy-icon {");
        out.println("font-size: 70px;");
        out.println("color: #facc15;");
        out.println("}");

        out.println(".score-display {");
        out.println("background: #f5f3ff;");
        out.println("border-radius: 15px;");
        out.println("padding: 25px;");
        out.println("text-align: center;");
        out.println("margin-bottom: 25px;");
        out.println("}");

        out.println(".score-number {");
        out.println("font-size: 38px;");
        out.println("font-weight: 800;");
        out.println("color: #6d28d9;");
        out.println("}");

        out.println(".detail-box {");
        out.println("background: #f8fafc;");
        out.println("padding: 16px;");
        out.println("border-radius: 10px;");
        out.println("margin-bottom: 15px;");
        out.println("}");

        out.println(".detail-label {");
        out.println("font-size: 12px;");
        out.println("font-weight: bold;");
        out.println("color: #64748b;");
        out.println("text-transform: uppercase;");
        out.println("}");

        out.println(".detail-value {");
        out.println("font-size: 17px;");
        out.println("font-weight: 600;");
        out.println("color: #1e293b;");
        out.println("}");

        out.println(".home-btn {");
        out.println("background: linear-gradient(135deg, #7c3aed, #4f46e5);");
        out.println("color: white;");
        out.println("padding: 13px 35px;");
        out.println("border-radius: 10px;");
        out.println("text-decoration: none;");
        out.println("font-weight: bold;");
        out.println("display: inline-block;");
        out.println("}");

        out.println(".home-btn:hover {");
        out.println("background: #5b21b6;");
        out.println("color: white;");
        out.println("}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<div class='card shadow-lg result-card'>");

        // Header

        out.println("<div class='result-header'>");

        out.println("<div class='trophy-icon'>");
        out.println("<i class='bi bi-trophy-fill'></i>");
        out.println("</div>");

        out.println("<h2 class='fw-bold mt-3'>HIGH SCORE RECORDED!</h2>");

        out.println("<p class='mb-0'>Your legendary arcade performance has been saved.</p>");

        out.println("</div>");

        // Result Details

        out.println("<div class='card-body p-4 p-md-5'>");

        out.println("<div class='score-display'>");

        out.println("<h6 class='text-secondary fw-bold'>YOUR FINAL SCORE</h6>");

        out.println("<div class='score-number'>"
                + arcadeScoreDto.getFinalScore()
                + "</div>");

        out.println("<span class='badge bg-warning text-dark mt-2'>");
        out.println("<i class='bi bi-star-fill me-1'></i>");
        out.println("Arcade Champion");
        out.println("</span>");

        out.println("</div>");

        out.println("<h4 class='text-primary fw-bold mb-4'>Player Statistics</h4>");

        // Player Initials

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Player Initials</div>");

        out.println("<div class='detail-value'>"
                + arcadeScoreDto.getPlayerInitials()
                + "</div>");

        out.println("</div>");

        // Arcade Machine

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Arcade Machine</div>");

        out.println("<div class='detail-value'>"
                + arcadeScoreDto.getArcadeMachine()
                + "</div>");

        out.println("</div>");

        // Final Score

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Final Score</div>");

        out.println("<div class='detail-value'>"
                + arcadeScoreDto.getFinalScore()
                + "</div>");

        out.println("</div>");

        // Coins Used

        out.println("<div class='detail-box'>");

        out.println("<div class='detail-label'>Coins Used</div>");

        out.println("<div class='detail-value'>"
                + arcadeScoreDto.getCoinsUsed()
                + "</div>");

        out.println("</div>");

        out.println("<div class='alert alert-success text-center mt-4'>");

        out.println("<i class='bi bi-check-circle-fill me-2'></i>");

        out.println("<strong>Your arcade score has been recorded successfully!</strong>");

        out.println("</div>");

        out.println("<div class='text-center mt-4'>");

        out.println("<a href='arcade-score.html' class='home-btn'>");

        out.println("<i class='bi bi-controller me-2'></i>");

        out.println("Submit Another Score");

        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("<div class='card-footer text-center text-muted py-3'>");

        out.println("<i class='bi bi-trophy-fill me-1'></i>");

        out.println("Retro Arcade Hall of Fame System");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");

    }
}
