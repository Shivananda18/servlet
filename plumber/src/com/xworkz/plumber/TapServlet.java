package com.xworkz.plumber;
import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.util.Enumeration;


@WebServlet(urlPatterns = "/tap",loadOnStartup = 1)//
public class TapServlet extends GenericServlet {


    public  TapServlet(){
        System.out.println("created tap servlet....");
    }
    @Override   
    public void service(ServletRequest servletRequest, ServletResponse servletResponse){
            
        System.out.println("service inside TapServlet...");
Thread newThread=Thread.currentThread();
        System.out.println("thread 1 name : "+newThread.getName());
        System.out.println("thread is alive : "+newThread.isAlive());
        long id=newThread.getId(); //get  thread id this id remains same when we send request again one ip Address .
        System.out.println("thread Id : "+id);
        int priority=newThread.getPriority();
        System.out.println("priority :  "+priority);
        newThread.setPriority(2);
        System.out.println("set priority as 2 for new thread : "+newThread);

/*

        Thread thread= Thread.currentThread();
        System.out.println("thread 2 get ID : "+thread.getId());
        System.out.println("thread 2 get Name : "+thread.getName());
        System.out.println("thread priority : "+thread.getPriority());
        Thread.State state=thread.getState();
        System.out.println("state : "+state);
        boolean interrupted=thread.isInterrupted();
        System.out.println("interrupted : "+interrupted);
        thread.setName("shiva");
        System.out.println("set name for thread  : "+thread);
        thread.setPriority(1);
        System.out.println("thread priority  set to 1 : "+thread.getPriority());
*/




HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;//is used to get information about an HTTP request sent by the client to the server.

        System.out.println("get locale name : "+servletRequest.getLocalName());

        System.out.println("getLocalPort : "+servletRequest.getLocalPort());

String httpServletRequestRequestURI=httpServletRequest.getRequestURI();
        System.out.println( "httpServletRequestRequestURI : "+httpServletRequestRequestURI);

        StringBuffer stringBuffer=httpServletRequest.getRequestURL();
        System.out.println("getRequestURL : "+stringBuffer);

        Enumeration<String> headers=httpServletRequest.getHeaders("Postman-Token");
        System.out.println("headers : "+headers);

        String header=httpServletRequest.getHeader("Postman-Token");
        System.out.println("header : "+header);

        Enumeration<String> headerNames =httpServletRequest.getHeaderNames();
        System.out.println("headerNames : "+headerNames);

        String contextPath=httpServletRequest.getContextPath();
        System.out.println("contextPath : "+contextPath);

        String authType=httpServletRequest.getAuthType();
        System.out.println("authType : "+authType);

        String method=httpServletRequest.getMethod();
        System.out.println("get method in http request : "+method);

        String servletPath=httpServletRequest.getServletPath();
        System.out.println("servletPath : "+servletPath);

        String remoteUser=httpServletRequest.getRemoteUser();
        System.out.println("remoteUser : "+remoteUser);


    }

}
