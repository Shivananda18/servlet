package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/makeupItem",loadOnStartup =2)
public class MakeUpItemServlet extends GenericServlet {

    public MakeUpItemServlet(){
        System.out.println("MakeUpItemServlet created ...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String itemId = servletRequest.getParameter("itemId");
        String itemName = servletRequest.getParameter("itemName");
        String brand = servletRequest.getParameter("brand");
        String category = servletRequest.getParameter("category");
        String subCategory = servletRequest.getParameter("subCategory");
        String shadeName = servletRequest.getParameter("shadeName");
        String shadeCode = servletRequest.getParameter("shadeCode");
        String finishType = servletRequest.getParameter("finishType");
        String skinType = servletRequest.getParameter("skinType");
        String netWeight = servletRequest.getParameter("netWeight");
        String price = servletRequest.getParameter("price");
        String discountPercent = servletRequest.getParameter("discountPercent");
        String stockQuantity = servletRequest.getParameter("stockQuantity");
        String expiryDate = servletRequest.getParameter("expiryDate");
        String productImage = servletRequest.getParameter("productImage");

        System.out.println("itemId=" + itemId + ", itemName=" + itemName + ", brand=" + brand + ", category=" + category + ", subCategory=" + subCategory + ", shadeName=" + shadeName + ", shadeCode=" + shadeCode + ", finishType=" + finishType + ", skinType=" + skinType + ", netWeight=" + netWeight + ", price=" + price + ", discountPercent=" + discountPercent + ", stockQuantity=" + stockQuantity + ", expiryDate=" + expiryDate + ", productImage=" + productImage);


    }
}
