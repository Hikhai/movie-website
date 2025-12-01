package com.movieapp.servlet;

import java.io.IOException;
import java.util.List;

import com.movieapp.dao.WatchHistoryDAO;
import com.movieapp.model.Category;
import com.movieapp.model.Country;
import com.movieapp.model.EpisodeItem;
import com.movieapp.model.MovieDetail;
import com.movieapp.model.ServerEpisode;
import com.movieapp.model.User;
import com.movieapp.service.MovieApiService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet. http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http. HttpSession;

@WebServlet(name = "WatchServlet", urlPatterns = {"/xem-phim/*"})
public class WatchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MovieApiService movieApiService;
    private WatchHistoryDAO watchHistoryDAO;

    @Override
    public void init() throws ServletException {
        movieApiService = new MovieApiService();
        watchHistoryDAO = new WatchHistoryDAO();
        System.out.println("=== WatchServlet initialized!  ===");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== WatchServlet doGet called ===");

        String pathInfo = request.getPathInfo();
        System.out.println("pathInfo: " + pathInfo);

        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        String slug = pathInfo.substring(1);
        String episodeSlug = request.getParameter("tap");
        String serverParam = request.getParameter("server");

        System.out. println("slug: " + slug);
        System.out.println("episodeSlug: " + episodeSlug);
        System.out.println("serverParam: " + serverParam);

        int serverIndex = 0;
        try {
            if (serverParam != null && ! serverParam.isEmpty()) {
                serverIndex = Integer.parseInt(serverParam);
            }
        } catch (NumberFormatException e) {
            serverIndex = 0;
        }

        try {
            MovieDetail movie = movieApiService.getMovieDetailParsed(slug);
            System.out.println("movie: " + (movie != null ? movie.getName() : "NULL"));

            if (movie != null) {
                request.setAttribute("movie", movie);

                // Lưu lịch sử xem phim
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User user = (User) session.getAttribute("user");
                    if (user != null && movie.getEpisodes() != null && !movie.getEpisodes(). isEmpty()) {
                        String epName = "Tập 1";
                        String serverName = "";

                        if (serverIndex < movie.getEpisodes().size()) {
                            ServerEpisode server = movie.getEpisodes(). get(serverIndex);
                            serverName = server.getServerName();

                            if (episodeSlug != null) {
                                for (EpisodeItem ep : server.getEpisodes()) {
                                    if (ep.getSlug().equals(episodeSlug)) {
                                        epName = ep.getName();
                                        break;
                                    }
                                }
                            } else if (! server.getEpisodes().isEmpty()) {
                                epName = server.getEpisodes().get(0).getName();
                            }
                        }

                        String historyEpName = serverName + " - " + epName;
                        watchHistoryDAO.addHistory(user.getId(), slug, movie.getName(),
                                movie.getPosterUrl(), historyEpName, episodeSlug);
                    }
                }

                // Lấy danh sách thể loại và quốc gia cho header
                List<Category> categories = movieApiService.getCategoryList();
                List<Country> countries = movieApiService.getCountryList();
                request.setAttribute("categories", categories);
                request.setAttribute("countries", countries);

                System.out.println("Forwarding to watch.jsp");
                request.getRequestDispatcher("/WEB-INF/views/watch.jsp").forward(request, response);
            } else {
                System.out.println("Movie not found - sending 404");
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy phim");
            }
        } catch (Exception e) {
            System.err.println("WatchServlet Error: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}