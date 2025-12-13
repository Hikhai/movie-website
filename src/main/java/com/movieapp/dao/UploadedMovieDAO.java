package com. movieapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.movieapp.config.DatabaseConfig;
import com. movieapp.model.UploadedMovie;

public class UploadedMovieDAO {

    public boolean create(UploadedMovie movie) {
        String sql = "INSERT INTO uploaded_movies (name, description, poster_url, video_path, uploaded_by, year, quality, duration, is_active) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, movie. getName());
            stmt.setString(2, movie.getDescription());
            stmt.setString(3, movie.getPosterUrl());
            stmt.setString(4, movie.getVideoPath());
            stmt.setInt(5, movie.getUploadedBy());
            stmt.setInt(6, movie.getYear());
            stmt.setString(7, movie. getQuality());
            stmt.setString(8, movie.getDuration());
            stmt.setBoolean(9, movie.isActive());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<UploadedMovie> getAllActiveMovies() {
        List<UploadedMovie> movies = new ArrayList<>();
        String sql = "SELECT * FROM uploaded_movies WHERE is_active = TRUE ORDER BY created_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                movies.add(mapResultSetToMovie(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }

    public UploadedMovie getById(int id) {
        String sql = "SELECT * FROM uploaded_movies WHERE id = ?  AND is_active = TRUE";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt. setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs. next()) {
                return mapResultSetToMovie(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean update(UploadedMovie movie) {
        String sql = "UPDATE uploaded_movies SET name = ?, description = ?, poster_url = ?, quality = ?, duration = ?  WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, movie.getName());
            stmt.setString(2, movie.getDescription());
            stmt.setString(3, movie. getPosterUrl());
            stmt.setString(4, movie.getQuality());
            stmt.setString(5, movie.getDuration());
            stmt.setInt(6, movie.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "UPDATE uploaded_movies SET is_active = FALSE WHERE id = ?";
        try (Connection conn = DatabaseConfig. getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private UploadedMovie mapResultSetToMovie(ResultSet rs) throws SQLException {
        UploadedMovie movie = new UploadedMovie();
        movie.setId(rs.getInt("id"));
        movie.setName(rs. getString("name"));
        movie.setDescription(rs.getString("description"));
        movie.setPosterUrl(rs.getString("poster_url"));
        movie.setVideoPath(rs.getString("video_path"));
        movie.setUploadedBy(rs.getInt("uploaded_by"));
        movie.setYear(rs.getInt("year"));
        movie.setQuality(rs.getString("quality"));
        movie.setDuration(rs.getString("duration"));
        movie.setCreatedAt(rs.getTimestamp("created_at"));
        movie.setUpdatedAt(rs.getTimestamp("updated_at"));
        movie.setActive(rs.getBoolean("is_active"));
        return movie;
    }
}