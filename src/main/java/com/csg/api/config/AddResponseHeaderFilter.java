package com.csg.api.config;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@Component
public class AddResponseHeaderFilter  extends OncePerRequestFilter implements Filter {

    //防止站点劫持
    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
                                    FilterChain filterChain) throws ServletException, IOException {
        httpServletResponse.addHeader("X-Frame-Options", "SAMEORIGIN");
        httpServletResponse.setHeader("X-Content-Type-Options", "nosniff");
        httpServletResponse.setHeader("Content-Security-Policy", "default-src 'self'; script-src 'self' https://localhost; img-src 'self' https://localhost;");
        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }
}
