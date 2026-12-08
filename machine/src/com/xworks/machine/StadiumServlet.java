package com.xworks.machine;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebServlet(urlPatterns ="/stadium",loadOnStartup = 4)
public class StadiumServlet extends GenericServlet {
    public StadiumServlet(){
        System.out.println("StadiumServlet created..");
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        String name=httpServletRequest.getParameter("stadiumname");
        String type=httpServletRequest.getParameter("type");
        String location=httpServletRequest.getParameter("location");
        String seat=httpServletRequest.getParameter("seat");
        String pitch=httpServletRequest.getParameter("pitch");
        String cost=httpServletRequest.getParameter("cost");
        String ticketPrice=httpServletRequest.getParameter("ticketPrice");
        String lights=httpServletRequest.getParameter("nooflights");

        System.out.println("name "+name+"type :"+type+"location :"+location+"seat ;"+seat+"pitch :"+pitch+"cast"+cost+"ticketPrice"+ticketPrice+"nooflights "+lights);

        System.out.println("teamName : "+httpServletRequest.getHeader("teamName"));
        System.out.println("captain : "+httpServletRequest.getHeader("captain"));
    }
}
