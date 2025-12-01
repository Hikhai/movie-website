package com.movieapp.servlet;

import java.io.IOException;
import java.util.List;

import com.movieapp.dao.WatchHistoryDAO;
import com.movieapp.model.Category;
import com.movieapp. model.Country;
import com. movieapp.model.User;
import com.movieapp. model.WatchHistory;
import com.movieapp.service.MovieApiService;

import jakarta.servlet. ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http. HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/history")
public class HistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private WatchHistoryDAO watchHistoryDAO;
    private MovieApiService movieApiService;

    @Override
    public void init() throws ServletException {
        watchHistoryDAO = new WatchHistoryDAO();
        movieApiService = new MovieApiService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login?redirect=/history");
            return;
        }

        List<WatchHistory> histories = watchHistoryDAO.getHistoryByUserId(user.getId(), 50);
        request.setAttribute("histories", histories);

        // Sử dụng List
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request.setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/history.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user != null) {
            String action = request.getParameter("action");
            if ("clear".equals(action)) {
                watchHistoryDAO.clearHistory(user.getId());
            }
        }

        response.sendRedirect(request.getContextPath() + "/history");
    }
}