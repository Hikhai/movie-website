package com.movieapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com. movieapp.config.DatabaseConfig;
import com.movieapp.model.WatchHistory;

public class WatchHistoryDAO {

    public List<WatchHistory> getHistoryByUserId(int userId, int limit) {
        List<WatchHistory> histories = new ArrayList<>();
        String sql = "SELECT * FROM watch_history WHERE user_id = ? ORDER BY watched_at DESC LIMIT ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, limit);
            ResultSet rs = stmt. executeQuery();
            while (rs.next()) {
                histories. add(mapResultSetToWatchHistory(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return histories;
    }

    public boolean addHistory(int userId, String movieSlug, String movieName, String moviePoster,
                              String episodeName, String episodeSlug) {
        // Xóa entry cũ nếu có
        String deleteSql = "DELETE FROM watch_history WHERE user_id = ? AND movie_slug = ? AND episode_slug = ?";
        String insertSql = "INSERT INTO watch_history (user_id, movie_slug, movie_name, movie_poster, episode_name, episode_slug) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection()) {
            // Delete old entry
            try (PreparedStatement deleteStmt = conn.prepareStatement(deleteSql)) {
                deleteStmt.setInt(1, userId);
                deleteStmt.setString(2, movieSlug);
                deleteStmt. setString(3, episodeSlug);
                deleteStmt. executeUpdate();
            }

            // Insert new entry
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setInt(1, userId);
                insertStmt.setString(2, movieSlug);
                insertStmt. setString(3, movieName);
                insertStmt.setString(4, moviePoster);
                insertStmt.setString(5, episodeName);
                insertStmt.setString(6, episodeSlug);
                return insertStmt.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean clearHistory(int userId) {
        String sql = "DELETE FROM watch_history WHERE user_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private WatchHistory mapResultSetToWatchHistory(ResultSet rs) throws SQLException {
        WatchHistory history = new WatchHistory();
        history.setId(rs.getInt("id"));
        history.setUserId(rs.getInt("user_id"));
        history.setMovieSlug(rs.getString("movie_slug"));
        history.setMovieName(rs.getString("movie_name"));
        history.setMoviePoster(rs.getString("movie_poster"));
        history.setEpisodeName(rs.getString("episode_name"));
        history.setEpisodeSlug(rs.getString("episode_slug"));
        history.setWatchedAt(rs.getTimestamp("watched_at"));
        return history;
    }
}