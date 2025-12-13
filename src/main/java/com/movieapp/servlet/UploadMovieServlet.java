package com.movieapp.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file. Paths;

import com.movieapp.dao.UploadedMovieDAO;
import com.movieapp.model. UploadedMovie;
import com.movieapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/upload-movie")
@MultipartConfig(
    maxFileSize = 5000000000L,      // 5GB
    maxRequestSize = 5000000000L,
    fileSizeThreshold = 1000000     // 1MB
)
public class UploadMovieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UploadedMovieDAO uploadedMovieDAO;
    private static final String UPLOAD_DIR = "uploaded_movies";

    @Override
    public void init() throws ServletException {
        uploadedMovieDAO = new UploadedMovieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // Kiểm tra quyền admin
        if (user == null || !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/upload-movie.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // Kiểm tra quyền admin
        if (user == null || ! user.isAdmin()) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("{\"error\": \"Unauthorized\"}");
            return;
        }

        try {
            // Lấy dữ liệu form
            String movieName = request.getParameter("movieName");
            String movieDescription = request.getParameter("movieDescription");
            String movieYear = request.getParameter("movieYear");
            String movieQuality = request.getParameter("movieQuality");
            String movieDuration = request.getParameter("movieDuration");

            // Lấy file upload
            Part videoPart = request.getPart("videoFile");
            Part posterPart = request.getPart("posterFile");

            if (videoPart == null || videoPart.getSize() == 0) {
                response. setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"error\": \"Video file required\"}");
                return;
            }

            // Tạo thư mục upload nếu chưa có
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadPath);
            if (!uploadDir. exists()) {
                uploadDir. mkdirs();
            }

            // Lưu video file
            String videoFileName = System.currentTimeMillis() + "_" + getFileName(videoPart);
            String videoFilePath = uploadPath + File.separator + videoFileName;
            videoPart.write(videoFilePath);

            // Lưu poster file (optional)
            String posterFileName = "";
            if (posterPart != null && posterPart.getSize() > 0) {
                posterFileName = System.currentTimeMillis() + "_poster_" + getFileName(posterPart);
                String posterFilePath = uploadPath + File.separator + posterFileName;
                posterPart. write(posterFilePath);
            }

            // Tạo object UploadedMovie
            UploadedMovie movie = new UploadedMovie();
            movie.setName(movieName);
            movie.setDescription(movieDescription);
            movie. setYear(Integer.parseInt(movieYear));
            movie.setQuality(movieQuality);
            movie. setDuration(movieDuration);
            movie.setUploadedBy(user.getId());
            movie.setVideoPath(UPLOAD_DIR + "/" + videoFileName);
            movie. setPosterUrl(posterFileName. isEmpty() ? "" : UPLOAD_DIR + "/" + posterFileName);

            // Lưu vào database
            if (uploadedMovieDAO.create(movie)) {
                response. setStatus(HttpServletResponse.SC_OK);
                response.getWriter().write("{\"success\":  true, \"message\": \"Movie uploaded successfully\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("{\"error\": \"Failed to save movie\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "";
    }
}