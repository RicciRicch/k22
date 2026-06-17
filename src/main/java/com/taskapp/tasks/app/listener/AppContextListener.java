/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/ServletListener.java to edit this template
 */
package com.taskapp.tasks.app.listener;

import com.taskapp.tasks.app.config.AppConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Web application lifecycle listener.
 *
 * @author ThinkPad
 */
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        
        //ko sme da se prijavi
        List<String> allowedUsers = new ArrayList<>();
        allowedUsers.add("marko");
        allowedUsers.add("jovana");
        allowedUsers.add("petar");
        allowedUsers.add("ana");
        
        //ko je trenutno prijavljen
        Set<String> onlineUsers = new HashSet<>();
        
        //ko se ikada prijavio
        Set<String> everLoggedIn = new HashSet<>();
        
        //sve ovo cuvamo u ServletContext - dostupan svuda u aplikaciji
        ctx.setAttribute("allowedUsers", allowedUsers);
        ctx.setAttribute("onlineUsers", onlineUsers);
        ctx.setAttribute("everLoggedIn", everLoggedIn);
        
        ApplicationContext springContext = new AnnotationConfigApplicationContext(AppConfig.class);
        ctx.setAttribute("springContext", springContext);
        
        ctx.log(">>> APP POKRENUT: liste korisnika su spremne");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        //ne moramo nista posebno ovde da cistimo
    }
}
