package hu.progtech.amoba;

import java.sql.*;
import java.util.*;

public class HighScoreDao {
    private final String url = "jdbc:sqlite:highscore.db";

    public HighScoreDao() {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (Exception ignored) {}

        try (Connection c = DriverManager.getConnection(url)) {
            try (Statement s = c.createStatement()) {
                s.executeUpdate("CREATE TABLE IF NOT EXISTS scores(name TEXT PRIMARY KEY, wins INTEGER)");
            }
        } catch (Exception e) {
            System.err.println("DB init: " + e.getMessage());
        }
    }

    public void addWin(String name) {
        try (Connection c = DriverManager.getConnection(url)) {
            try (PreparedStatement p = c.prepareStatement(
                "INSERT INTO scores(name,wins) VALUES(?,1) " +
                "ON CONFLICT(name) DO UPDATE SET wins = wins+1")) {
                p.setString(1, name);
                p.executeUpdate();
            }
        } catch (Exception e) {
            System.err.println("DB write: " + e.getMessage());
        }
    }

    public List<String> getAll() {
        List<String> out = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(url)) {
            try (Statement s = c.createStatement();
                 ResultSet rs = s.executeQuery("SELECT name,wins FROM scores ORDER BY wins DESC")) {
                while (rs.next())
                    out.add(rs.getString(1)+": "+rs.getInt(2));
            }
        } catch (Exception e) {
            System.err.println("DB read: " + e.getMessage());
        }
        return out;
    }
}
