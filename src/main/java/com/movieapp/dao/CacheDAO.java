package com.movieapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com. movieapp.config.DatabaseConfig;

public class CacheDAO {

    public String getCache(String cacheKey) {
        String sql = "SELECT cache_data FROM movie_cache WHERE cache_key = ?  AND expires_at > NOW()";
        try (Connection conn = DatabaseConfig. getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cacheKey);
            ResultSet rs = stmt. executeQuery();
            if (rs.next()) {
                return rs.getString("cache_data");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean setCache(String cacheKey, String cacheData, String cacheType, int expiresInMinutes) {
        String sql = "INSERT INTO movie_cache (cache_key, cache_data, cache_type, expires_at) " +
                     "VALUES (?, ?, ?, DATE_ADD(NOW(), INTERVAL ?  MINUTE)) " +
                     "ON DUPLICATE KEY UPDATE cache_data = ?, expires_at = DATE_ADD(NOW(), INTERVAL ? MINUTE)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cacheKey);
            stmt.setString(2, cacheData);
            stmt.setString(3, cacheType);
            stmt. setInt(4, expiresInMinutes);
            stmt. setString(5, cacheData);
            stmt.setInt(6, expiresInMinutes);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteCache(String cacheKey) {
        String sql = "DELETE FROM movie_cache WHERE cache_key = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn. prepareStatement(sql)) {
            stmt.setString(1, cacheKey);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void cleanupExpiredCache() {
        String sql = "DELETE FROM movie_cache WHERE expires_at < NOW()";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}