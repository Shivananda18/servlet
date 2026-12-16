package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.Writer;
import java.util.stream.Stream;

@WebServlet(urlPatterns = "/movie",loadOnStartup = 1)
public class MovieServlet extends GenericServlet {

    public  MovieServlet(){
        System.out.println("MovieServlet created...");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String name=servletRequest.getParameter("movieName");

        String price=servletRequest.getParameter("MoviePrice");

        int moviePrice=Integer.parseInt(price);
        Writer printWriter=servletResponse.getWriter();
        if (moviePrice>0){
            System.out.println("moviePrice is valid");
            printWriter.write("moviePrice is valid");
        }else{
            System.out.println("movie price is not valid");
            printWriter.write("movie price is not valid");
        }
        String rating=servletRequest.getParameter("rating");
        double movieRating=Double.parseDouble(rating);
        if (movieRating>0){
            System.out.println("rating is valid");
            printWriter.write("rating is valid");
        }else {
            System.out.println("rating is not valid");
            printWriter.write("rating is not valid");
        }
        String language=servletRequest.getParameter("language");
        String format=servletRequest.getParameter("format");
        String genres=servletRequest.getParameter("genres");
        String cast=servletRequest.getParameter("cast");

        System.out.println("name : "+name+"price : "+price+"rating : "+rating+"language : "+language+"format : "+format+"genres : "+genres+"cast : "+cast);

    }
}
