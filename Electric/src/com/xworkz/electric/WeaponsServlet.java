package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;


@WebServlet(urlPatterns = "/weapons",loadOnStartup = 5)
public class WeaponsServlet extends GenericServlet {

    public WeaponsServlet(){
        System.out.println("WeaponsServlet created...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        Writer printWriter = servletResponse.getWriter();
        String weaponId = servletRequest.getParameter("weaponId");
        String weaponName = servletRequest.getParameter("weaponName");
        String weaponType = servletRequest.getParameter("weaponType");
        String category = servletRequest.getParameter("category");
        String damage = servletRequest.getParameter("damage");

        int damages = Integer.parseInt(damage);
        if (damages > 70) {
            printWriter.write("damage is valid\n");
        } else {
            printWriter.write("damage is invalid\n");
        }

        String range = servletRequest.getParameter("range");
        String fireRate = servletRequest.getParameter("fireRate");
        float fireRates = Float.parseFloat(fireRate);
        if (fireRates >= 0) {
            printWriter.write("fire rate is valid\n");
        } else {
            printWriter.write("fire rate is invalid\n");
        }
        String magazineSize = servletRequest.getParameter("magazineSize");
        int size = Integer.parseInt(magazineSize);
        if (size >= 1) {
            printWriter.write("magazine size is valid");
        } else {
            printWriter.write("magazine size is invalid..");
        }
        String ammoType = servletRequest.getParameter("ammoType");
        String weight = servletRequest.getParameter("weight");
        String originCountry = servletRequest.getParameter("originCountry");


        System.out.println("weaponId : " + weaponId + "weaponName : " + weaponName + "weaponType : " + weaponType + "category : " + category + "damage : " + damage + "range : " + range + "fireRate: " + fireRate + "ammoType : " + ammoType + "weight : " + weight + "originCountry : " + originCountry);

    }
}
