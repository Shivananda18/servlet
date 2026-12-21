package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/searchProduct",loadOnStartup = 2)
public class SearchProductServlet extends GenericServlet {


    public SearchProductServlet(){
        System.out.println("SearchProduct created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String search= servletRequest.getParameter("search");
        String category = servletRequest.getParameter("category");
        String subCategory = servletRequest.getParameter("subCategory");
        String brand = servletRequest.getParameter("brand");
        String minPrice = servletRequest.getParameter("minPrice");
        String maxPrice = servletRequest.getParameter("maxPrice");
        String minDiscount = servletRequest.getParameter("minDiscount");
        String minRating = servletRequest.getParameter("minRating");
        String color = servletRequest.getParameter("color");
        String condition = servletRequest.getParameter("condition");
        String sellerName = servletRequest.getParameter("sellerName");
        String deliveryPincode = servletRequest.getParameter("deliveryPincode");
        String sortBy = servletRequest.getParameter("sortBy");
        String freeDelivery = servletRequest.getParameter("freeDelivery");
        String inStock = servletRequest.getParameter("inStock");


        System.out.println("search : " + search + ", category : " + category + ", subCategory : " + subCategory
                + ", brand : " + brand + ", minPrice : " + minPrice + ", maxPrice : " + maxPrice
                + ", minDiscount : " + minDiscount + ", minRating : " + minRating + ", color : " + color
                + ", condition : " + condition + ", sellerName : " + sellerName
                + ", deliveryPincode : " + deliveryPincode + ", sortBy : " + sortBy
                + ", freeDelivery : " + freeDelivery + ", inStock : " + inStock);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Search results for: " + (search != null ? search : "All Products") + "</h3>");

    }
}
