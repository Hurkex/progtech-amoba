
package hu.progtech.amoba;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class HighScoreDao {
    private final String url = "jdbc:sqlite:amoba.db";

    public HighScoreDao() {
        inicializal();
    }

    private void inicializal() {
        try (Connection c = DriverManager.getConnection(url)) {
            try (Statement s = c.createStatement()) {
                s.executeUpdate("CREATE TABLE IF NOT EXISTS scores(" +
                        "name TEXT PRIMARY KEY," +
                        "wins INTEGER NOT NULL" +
                        ")");
            }
        } catch (SQLException e) {
            System.err.println("DB init hiba: " + e.getMessage());
        }
    }

    public void hozzaadVagyNovel(String jatekosNev) {
        try (Connection c = DriverManager.getConnection(url)) {
            c.setAutoCommit(false);
            int aktualis = 0;
            try (PreparedStatement ps = c.prepareStatement("SELECT wins FROM scores WHERE name = ?")) {
                ps.setString(1, jatekosNev);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        aktualis = rs.getInt("wins");
                    }
                }
            }
            if (aktualis == 0) {
                try (PreparedStatement ins = c.prepareStatement("INSERT INTO scores(name, wins) VALUES(?, ?)")) {
                    ins.setString(1, jatekosNev);
                    ins.setInt(2, 1);
                    ins.executeUpdate();
                }
            } else {
                try (PreparedStatement upd = c.prepareStatement("UPDATE scores SET wins = ? WHERE name = ?")) {
                    upd.setInt(1, aktualis + 1);
                    upd.setString(2, jatekosNev);
                    upd.executeUpdate();
                }
            }
            c.commit();
        } catch (SQLException e) {
            System.err.println("DB mentés hiba: " + e.getMessage());
        }
    }

    public List<JatekosEredmeny> osszesEredmeny() {
        List<JatekosEredmeny> lista = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(url)) {
            try (PreparedStatement ps = c.prepareStatement("SELECT name, wins FROM scores ORDER BY wins DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        lista.add(new JatekosEredmeny(rs.getString("name"), rs.getInt("wins")));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("DB lekérdezés hiba: " + e.getMessage());
        }
        return lista;
    }
}
