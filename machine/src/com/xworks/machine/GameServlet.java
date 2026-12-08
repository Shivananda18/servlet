package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns ="/game",loadOnStartup = 3)
public class GameServlet extends GenericServlet {
    public GameServlet(){
        System.out.println("game Servlet....");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        servletResponse.getWriter().println("servlet response");

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
      String id=httpServletRequest.getParameter("id");
       String name = httpServletRequest.getParameter("name");
       String storage= httpServletRequest.getParameter("storage");
        String type=httpServletRequest.getParameter("type");
       String perform= httpServletRequest.getParameter("performance");
       String speed= httpServletRequest.getParameter("speed");
        String rating=httpServletRequest.getParameter("rating");
        String login=httpServletRequest.getParameter("loginthrough");

        System.out.println("id :"+id+"name : "+login+"storage : "+storage+"name : "+name+"type : "+type+"perform : "+perform+"speed : "+speed+"rating :"+rating);

        System.out.println("headerName : "+httpServletRequest.getHeader("available"));
        System.out.println("origin : "+httpServletRequest.getHeader("origin"));


    }
}
