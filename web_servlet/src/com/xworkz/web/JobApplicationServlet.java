package com.xworkz.web;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/job",loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    public JobApplicationServlet(){
        System.out.println("JobApplication created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String applicantName = servletRequest.getParameter("applicantName");
        String email = servletRequest.getParameter("email");
        String mobile = servletRequest.getParameter("mobile");
        String dob = servletRequest.getParameter("dob");
        String city = servletRequest.getParameter("city");
        String qualification = servletRequest.getParameter("qualification");
        String role = servletRequest.getParameter("role");
        String experience = servletRequest.getParameter("experience");
        String skills = servletRequest.getParameter("skills");
        String currentCompany = servletRequest.getParameter("currentCompany");
        String expectedSalary = servletRequest.getParameter("expectedSalary");
        String noticePeriod = servletRequest.getParameter("noticePeriod");
        String relocate = servletRequest.getParameter("relocate");
        String coverNote = servletRequest.getParameter("coverNote");


        System.out.println("applicantName : " + applicantName + ", email : " + email + ", mobile : " + mobile
                + ", dob : " + dob + ", city : " + city + ", qualification : " + qualification
                + ", role : " + role + ", experience : " + experience + ", skills : " + skills
                + ", currentCompany : " + currentCompany + ", expectedSalary : " + expectedSalary
                + ", noticePeriod : " + noticePeriod + ", relocate : " + relocate
                + ", coverNote : " + coverNote);


        servletResponse.setContentType("text/html");
        servletResponse.getWriter().println("<h3>Application submitted successfully for " + applicantName + "!</h3>");

    }
}
