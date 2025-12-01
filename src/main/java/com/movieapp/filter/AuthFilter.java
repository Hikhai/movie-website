package com.movieapp.filter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.movieapp.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http. HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final List<String> PROTECTED_PATHS = Arrays.asList(
        "/favorites",
        "/history",
        "/profile"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String path = httpRequest.getServletPath();
        HttpSession session = httpRequest.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // Set user attribute for all requests
        httpRequest.setAttribute("currentUser", user);

        // Check if path requires authentication
        boolean isProtectedPath = PROTECTED_PATHS.stream(). anyMatch(path::startsWith);

        if (isProtectedPath && user == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login? redirect=" + path);
            return;
        }

        chain. doFilter(request, response);
    }

    @Override
    public void destroy() {}
}