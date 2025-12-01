package com.movieapp.servlet;

import java. io.IOException;
import java. util.List;

import com. movieapp.dao.UserDAO;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.User;
import com.movieapp. service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta. servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;
    private MovieApiService movieApiService;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        movieApiService = new MovieApiService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        // Sử dụng List
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request.setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullName = request.getParameter("fullName");

        // Validation
        if (username == null || username.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.isEmpty()) {
            request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin");
            doGet(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu xác nhận không khớp");
            request.setAttribute("username", username);
            request.setAttribute("email", email);
            request.setAttribute("fullName", fullName);
            doGet(request, response);
            return;
        }

        if (password.length() < 6) {
            request.setAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự");
            request. setAttribute("username", username);
            request.setAttribute("email", email);
            request.setAttribute("fullName", fullName);
            doGet(request, response);
            return;
        }

        if (userDAO.isUsernameExists(username. trim())) {
            request. setAttribute("error", "Tên đăng nhập đã tồn tại");
            request.setAttribute("email", email);
            request.setAttribute("fullName", fullName);
            doGet(request, response);
            return;
        }

        if (userDAO.isEmailExists(email.trim())) {
            request.setAttribute("error", "Email đã được sử dụng");
            request.setAttribute("username", username);
            request.setAttribute("fullName", fullName);
            doGet(request, response);
            return;
        }

        User user = new User();
        user.setUsername(username. trim());
        user.setEmail(email.trim());
        user.setPassword(password);
        user.setFullName(fullName != null ? fullName.trim() : username.trim());

        if (userDAO.create(user)) {
            request.setAttribute("success", "Đăng ký thành công!  Vui lòng đăng nhập.");

            // Sử dụng List
            List<Category> categories = movieApiService.getCategoryList();
            List<Country> countries = movieApiService.getCountryList();
            request.setAttribute("categories", categories);
            request.setAttribute("countries", countries);

            request. getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        } else {
            request. setAttribute("error", "Có lỗi xảy ra, vui lòng thử lại");
            doGet(request, response);
        }
    }
}