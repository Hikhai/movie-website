package com.movieapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java. util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.movieapp.dao.FavoriteDAO;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.Favorite;
import com.movieapp.model.User;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet. http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http. HttpSession;

@WebServlet(name = "FavoriteServlet", urlPatterns = {"/favorites"})
public class FavoriteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private FavoriteDAO favoriteDAO;
    private MovieApiService movieApiService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        favoriteDAO = new FavoriteDAO();
        movieApiService = new MovieApiService();
        gson = new Gson();
        System.out.println("=== FavoriteServlet initialized!  ===");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== FavoriteServlet doGet called ===");

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login?redirect=/favorites");
            return;
        }

        List<Favorite> favorites = favoriteDAO.getFavoritesByUserId(user.getId());
        request.setAttribute("favorites", favorites);
        System.out.println("Favorites count: " + favorites.size());

        // Lấy danh sách thể loại và quốc gia cho header
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request.setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/favorites.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== FavoriteServlet doPost called ===");

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        Map<String, Object> result = new HashMap<>();

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            result. put("success", false);
            result.put("message", "Vui lòng đăng nhập");
            out.print(gson. toJson(result));
            out.flush();
            return;
        }

        String action = request.getParameter("action");
        String movieSlug = request.getParameter("slug");
        String movieName = request.getParameter("name");
        String moviePoster = request.getParameter("poster");
        String yearStr = request.getParameter("year");

        System.out.println("action: " + action);
        System.out.println("slug: " + movieSlug);

        int movieYear = 0;
        if (yearStr != null && !yearStr.isEmpty()) {
            try {
                movieYear = Integer.parseInt(yearStr);
            } catch (NumberFormatException e) {
                movieYear = 0;
            }
        }

        if (action == null || action.isEmpty()) {
            result. put("success", false);
            result.put("message", "Thiếu tham số action");
            out. print(gson.toJson(result));
            out.flush();
            return;
        }

        if (movieSlug == null || movieSlug.isEmpty()) {
            result. put("success", false);
            result.put("message", "Thiếu tham số slug");
            out.print(gson. toJson(result));
            out.flush();
            return;
        }

        try {
            if ("add".equals(action)) {
                boolean success = favoriteDAO.addFavorite(user.getId(), movieSlug, movieName, moviePoster, movieYear);
                result.put("success", success);
                result.put("message", success ? "Đã thêm vào yêu thích" : "Có lỗi xảy ra");
            } else if ("remove".equals(action)) {
                boolean success = favoriteDAO.removeFavorite(user.getId(), movieSlug);
                result. put("success", success);
                result.put("message", success ?  "Đã xóa khỏi yêu thích" : "Có lỗi xảy ra");
            } else {
                result.put("success", false);
                result.put("message", "Hành động không hợp lệ");
            }
        } catch (Exception e) {
            System.err.println("FavoriteServlet Error: " + e.getMessage());
            e.printStackTrace();
            result.put("success", false);
            result.put("message", "Lỗi server");
        }

        out.print(gson.toJson(result));
        out.flush();
    }
}