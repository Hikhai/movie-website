package com.movieapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java. util. List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com. movieapp.model.Category;
import com.movieapp. model.Country;
import com. movieapp.model.Movie;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet. annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet. http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SearchServlet", urlPatterns = {"/tim-kiem", "/search", "/api/search"})
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;
    private Gson gson;

    @Override
    public void init() throws ServletException {
        movieApiService = new MovieApiService();
        gson = new Gson();
        System.out.println("=== SearchServlet initialized!  ===");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getServletPath();
        System.out.println("SearchServlet - path: " + pathInfo);

        // API endpoint cho autocomplete
        if ("/api/search".equals(pathInfo)) {
            handleApiSearch(request, response);
            return;
        }

        // Trang tìm kiếm thông thường
        handlePageSearch(request, response);
    }

    // API tìm kiếm cho autocomplete
    private void handleApiSearch(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String keyword = request.getParameter("keyword");

        if (keyword == null || keyword.trim().isEmpty() || keyword.trim().length() < 2) {
            out.print("[]");
            out.flush();
            return;
        }

        keyword = keyword.trim();
        System.out.println("API Search keyword: " + keyword);

        try {
            JsonObject searchResponse = movieApiService.searchMovies(keyword, 1);

            if (searchResponse != null && searchResponse.has("data")) {
                JsonObject data = searchResponse.getAsJsonObject("data");
                if (data.has("items")) {
                    JsonArray items = data.getAsJsonArray("items");
                    List<Movie> movies = movieApiService.parseMovieList(items);

                    // Chỉ lấy 8 kết quả cho autocomplete
                    if (movies.size() > 8) {
                        movies = movies.subList(0, 8);
                    }

                    out.print(gson.toJson(movies));
                    out.flush();
                    return;
                }
            }
        } catch (Exception e) {
            System.err.println("API Search error: " + e.getMessage());
            e.printStackTrace();
        }

        out.print("[]");
        out.flush();
    }

    // Trang tìm kiếm
    private void handlePageSearch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String pageStr = request.getParameter("page");
        int page = 1;

        try {
            if (pageStr != null && ! pageStr.isEmpty()) {
                page = Integer. parseInt(pageStr);
                if (page < 1) {
					page = 1;
				}
            }
        } catch (NumberFormatException e) {
            page = 1;
        }

        System.out.println("Page Search - keyword: " + keyword + ", page: " + page);

        if (keyword != null && ! keyword.trim().isEmpty()) {
            keyword = keyword.trim();

            try {
                JsonObject searchResponse = movieApiService.searchMovies(keyword, page);

                if (searchResponse != null && searchResponse.has("data")) {
                    JsonObject data = searchResponse.getAsJsonObject("data");

                    // Parse items
                    if (data.has("items")) {
                        JsonArray items = data.getAsJsonArray("items");
                        List<Movie> movies = movieApiService.parseMovieList(items);
                        request.setAttribute("movies", movies);
                        System.out.println("Found " + movies.size() + " movies");
                    }

                    // Parse pagination
                    if (data.has("params")) {
                        JsonObject params = data.getAsJsonObject("params");
                        if (params.has("pagination")) {
                            JsonObject pagination = params.getAsJsonObject("pagination");

                            int currentPage = pagination.has("currentPage") ?
                                pagination.get("currentPage").getAsInt() : 1;
                            int totalPages = pagination.has("totalPages") ?
                                pagination. get("totalPages").getAsInt() : 1;
                            int totalItems = pagination.has("totalItems") ?
                                pagination.get("totalItems").getAsInt() : 0;

                            request.setAttribute("currentPage", currentPage);
                            request.setAttribute("totalPages", totalPages);
                            request.setAttribute("totalItems", totalItems);
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Search error: " + e.getMessage());
                e.printStackTrace();
            }
        }

        request.setAttribute("keyword", keyword);

        // Lấy categories và countries cho header
        List<Category> categories = movieApiService.getCategoryList();
        List<Country> countries = movieApiService.getCountryList();
        request.setAttribute("categories", categories);
        request.setAttribute("countries", countries);

        request.getRequestDispatcher("/WEB-INF/views/search. jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        if (keyword != null && !keyword.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/tim-kiem? keyword=" +
                java.net.URLEncoder.encode(keyword. trim(), "UTF-8"));
        } else {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}