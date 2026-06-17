/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taskapp.tasks.app.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 *
 * @author ThinkPad
 */
public class AuthFilter implements Filter{

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest)sr;
        HttpServletResponse resp = (HttpServletResponse)sr1;
        
        //uzimamo putanju bez imena aplikacije
        String path = req.getRequestURI().substring(req.getContextPath().length());
        
        //ove putanje su dostupne bez prijave
        boolean javnaPutanja = path.equals("/login") || path.equals("/");
        
        //proveravamo da li korisnik ima aktivnu sesiju
        HttpSession session = req.getSession(false);
        boolean prijavljen = session != null && session.getAttribute("user") != null;
        
        if(javnaPutanja || prijavljen){
            fc.doFilter(sr, sr1);//propusti dalje
        }else{
            resp.sendRedirect(req.getContextPath() + "/login");//vrati na login
        }
    }
    
}
