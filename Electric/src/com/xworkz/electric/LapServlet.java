package com.xworkz.electric;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;

@WebServlet(urlPatterns = "/read",loadOnStartup = 10)
@MultipartConfig
public class LapServlet extends GenericServlet {

    public LapServlet(){
        System.out.println("LapServlet created...");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("dummy");

        if (filePart != null || filePart.getSize() > 0) {

            Path fileName = Paths.get(filePart.getSubmittedFileName()).getFileName();
            filePart.write("D:/Downloads" + fileName);
            servletResponse.getWriter().println("file is reading..." + fileName);
        }


        Collection<Part> fileParts = httpServletRequest.getParts().stream().filter(part -> "dummy".equals(part.getName()) && part.getSize() >= 1).toList();

/*        for (Part parts:fileParts){
            Path fileName=Paths.get(parts.getSubmittedFileName()).getFileName();
        }
    }*/
    }
}
