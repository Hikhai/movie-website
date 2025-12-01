package com.movieapp.servlet;

import java.io.IOException;
import java.util.List;

import com.movieapp.dao.FavoriteDAO;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.MovieDetail;
import com.movieapp.model.User;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet. http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http. HttpSession;

@WebServlet(name = "MovieDetailServlet", urlPatterns = {"/phim/*"})
public class MovieDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;
    private FavoriteDAO favoriteDAO;

    @Override
    public void init() throws ServletException {
        movieApiService = new MovieApiService();
        favoriteDAO = new FavoriteDAO();
        System.out. println("MovieDetailServlet initialized!");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pathInfo = request.getPathInfo();
        System.out. println("MovieDetailServlet - pathInfo: " + pathInfo);

        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        String slug = pathInfo.substring(1);
        System.out.println("MovieDetailServlet - slug: " + slug);

        try {
            // Lấy chi tiết phim
            MovieDetail movie = movieApiService.getMovieDetailParsed(slug);
            System.out.println("MovieDetailServlet - movie: " + (movie != null ? movie.getName() : "NULL"));

            if (movie != null) {
                request.setAttribute("movie", movie);

                // Kiểm tra yêu thích
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User user = (User) session.getAttribute("user");
                    if (user != null) {
                        boolean isFavorite = favoriteDAO. isFavorite(user.getId(), slug);
                        request.setAttribute("isFavorite", isFavorite);
                    }
                }

                // Lấy danh sách thể loại và quốc gia cho header
                List<Category> categories = movieApiService.getCategoryList();
                List<Country> countries = movieApiService.getCountryList();
                request. setAttribute("categories", categories);
                request.setAttribute("countries", countries);

                System.out. println("MovieDetailServlet - forwarding to movie-detail.jsp");
                request.getRequestDispatcher("/WEB-INF/views/movie-detail.jsp").forward(request, response);
            } else {
                System.out. println("MovieDetailServlet - Movie not found");
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy phim");
            }
        } catch (Exception e) {
            System.err.println("MovieDetailServlet Error: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}