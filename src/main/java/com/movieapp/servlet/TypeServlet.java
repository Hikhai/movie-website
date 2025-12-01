package com.movieapp.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

@WebServlet("/danh-sach/*")
public class TypeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;
    private static final Map<String, String> TYPE_NAMES = new HashMap<>();

    static {
        TYPE_NAMES.put("phim-bo", "Phim Bộ");
        TYPE_NAMES.put("phim-le", "Phim Lẻ");
        TYPE_NAMES.put("hoat-hinh", "Hoạt Hình");
        TYPE_NAMES.put("tv-shows", "TV Shows");
        TYPE_NAMES.put("phim-vietsub", "Phim Vietsub");
        TYPE_NAMES.put("phim-thuyet-minh", "Phim Thuyết Minh");
        TYPE_NAMES. put("phim-long-tieng", "Phim Lồng Tiếng");
    }

    @Override
    public void init() throws ServletException {
        movieApiService = new MovieApiService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request. getContextPath() + "/home");
            return;
        }

        String type = pathInfo.substring(1);
        String pageStr = request.getParameter("page");
        int page = (pageStr != null && !pageStr.isEmpty()) ? Integer.parseInt(pageStr) : 1;

        JsonObject typeResponse = movieApiService.getMoviesByType(type, page);

        if (typeResponse != null && typeResponse.has("data")) {
            JsonObject data = typeResponse.getAsJsonObject("data");
            if (data.has("items")) {
                JsonArray items = data.getAsJsonArray("items");
                List<Movie> movies = movieApiService.parseMovieList(items);
                request.setAttribute("movies", movies);
            }

            if (data.has("params")) {
                JsonObject params = data.getAsJsonObject("params");
                JsonObject pagination = params.getAsJsonObject("pagination");
                request.setAttribute("currentPage", pagination.get("currentPage"). getAsInt());
                request. setAttribute("totalPages", pagination.get("totalPages").getAsInt());
            }
        }

        request.setAttribute("typeSlug", type);
        request.setAttribute("typeName", TYPE_NAMES.getOrDefault(type, type));

        // Sử dụng List
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request. setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/type.jsp").forward(request, response);
    }
}