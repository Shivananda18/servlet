package com.xworkz.web;

import javax.servlet.*;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@WebServlet(urlPatterns = "/lifeCycle",loadOnStartup = 1,
initParams = {@WebInitParam(name = "location",value = "D://download")})
public class LifeCycleServlet implements Servlet {
    Connection connection=null;
String location;
    public LifeCycleServlet(String location){
        System.out.println("LifeCycleServlet created...");
    }
    String url="jdbc:com.mysql://localhost:3306:LifeCycle";
    String userName="root";
    String password="Shivu@2003";


    @Override
    public void init(ServletConfig servletConfig) throws ServletException  {
        servletConfig.getInitParameter("location");
        try {
             connection= DriverManager.getConnection(url,userName,password);
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

    }

    @Override
    public String getServletInfo() {
        return "";
    }

    @Override
    public void destroy() {
        System.out.println("destroy method is Running...");
        try{
            connection.close();
    }catch (SQLException e){
            throw new RuntimeException();
        }
    }
}
