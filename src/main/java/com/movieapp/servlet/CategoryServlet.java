package com.movieapp.servlet;

import java.io.IOException;
import java.util.List;

import com. google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.Movie;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/the-loai/*")
public class CategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;

    @Override
    public void init() throws ServletException {
        movieApiService = new MovieApiService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        String category = pathInfo.substring(1);
        String pageStr = request.getParameter("page");
        int page = (pageStr != null && ! pageStr.isEmpty()) ? Integer. parseInt(pageStr) : 1;

        JsonObject categoryResponse = movieApiService.getMoviesByCategory(category, page);

        if (categoryResponse != null && categoryResponse.has("data")) {
            JsonObject data = categoryResponse.getAsJsonObject("data");
            if (data.has("items")) {
                JsonArray items = data.getAsJsonArray("items");
                List<Movie> movies = movieApiService.parseMovieList(items);
                request.setAttribute("movies", movies);
            }

            if (data.has("titlePage")) {
                request.setAttribute("categoryName", data.get("titlePage").getAsString());
            }

            if (data. has("params")) {
                JsonObject params = data.getAsJsonObject("params");
                JsonObject pagination = params.getAsJsonObject("pagination");
                request.setAttribute("currentPage", pagination.get("currentPage").getAsInt());
                request.setAttribute("totalPages", pagination.get("totalPages").getAsInt());
            }
        }

        request.setAttribute("categorySlug", category);

        // Sử dụng List
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request.setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(request, response);
    }
}