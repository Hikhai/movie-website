package com.movieapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.movieapp.config.DatabaseConfig;
import com.movieapp.model.Favorite;

public class FavoriteDAO {

    public List<Favorite> getFavoritesByUserId(int userId) {
        List<Favorite> favorites = new ArrayList<>();
        String sql = "SELECT * FROM favorites WHERE user_id = ?  ORDER BY added_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt. setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs. next()) {
                favorites.add(mapResultSetToFavorite(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return favorites;
    }

    public boolean addFavorite(int userId, String movieSlug, String movieName, String moviePoster, int movieYear) {
        String sql = "INSERT IGNORE INTO favorites (user_id, movie_slug, movie_name, movie_poster, movie_year) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setString(2, movieSlug);
            stmt.setString(3, movieName);
            stmt. setString(4, moviePoster);
            stmt.setInt(5, movieYear);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean removeFavorite(int userId, String movieSlug) {
        String sql = "DELETE FROM favorites WHERE user_id = ? AND movie_slug = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setString(2, movieSlug);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isFavorite(int userId, String movieSlug) {
        String sql = "SELECT COUNT(*) FROM favorites WHERE user_id = ? AND movie_slug = ? ";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setString(2, movieSlug);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e. printStackTrace();
        }
        return false;
    }

    private Favorite mapResultSetToFavorite(ResultSet rs) throws SQLException {
        Favorite favorite = new Favorite();
        favorite.setId(rs.getInt("id"));
        favorite.setUserId(rs.getInt("user_id"));
        favorite. setMovieSlug(rs. getString("movie_slug"));
        favorite.setMovieName(rs.getString("movie_name"));
        favorite.setMoviePoster(rs.getString("movie_poster"));
        favorite.setMovieYear(rs.getInt("movie_year"));
        favorite.setAddedAt(rs.getTimestamp("added_at"));
        return favorite;
    }
}