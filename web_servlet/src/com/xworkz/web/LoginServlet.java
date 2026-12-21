package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/login",loadOnStartup = 2)
public class LoginServlet extends GenericServlet {

    public LoginServlet(){
        System.out.println("UserRegistration created ....");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String username = servletRequest.getParameter("username");
        String email = servletRequest.getParameter("email");
        String mobile = servletRequest.getParameter("mobile");
        String password = servletRequest.getParameter("password");
        String securityPin = servletRequest.getParameter("securityPin");
        String otp = servletRequest.getParameter("otp");
        String accountType = servletRequest.getParameter("accountType");
        String loginMode = servletRequest.getParameter("loginMode");
        String securityQuestion = servletRequest.getParameter("securityQuestion");
        String securityAnswer = servletRequest.getParameter("securityAnswer");
        String captcha = servletRequest.getParameter("captcha");
        String language = servletRequest.getParameter("language");
        String deviceName = servletRequest.getParameter("deviceName");
        String loginTime = servletRequest.getParameter("loginTime");
        String rememberMe = servletRequest.getParameter("rememberMe");


        System.out.println("username : " + username + ", email : " + email + ", mobile : " + mobile
                + ", password : " + password + ", securityPin : " + securityPin + ", otp : " + otp
                + ", accountType : " + accountType + ", loginMode : " + loginMode
                + ", securityQuestion : " + securityQuestion + ", securityAnswer : " + securityAnswer
                + ", captcha : " + captcha + ", language : " + language + ", deviceName : " + deviceName
                + ", loginTime : " + loginTime + ", rememberMe : " + rememberMe);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Login submitted for " + username + "!</h3>");
    }

}
