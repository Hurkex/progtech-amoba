
package hu.progtech.amoba;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TablaFajlKezelo {

    public Tabla betoltVagyUres(String fajlNev, int alapSor, int alapOszlop) {
        File f = new File(fajlNev);
        if (!f.exists()) {
            return new Tabla(alapSor, alapOszlop);
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String elso = br.readLine();
            if (elso == null) return new Tabla(alapSor, alapOszlop);
            String[] darabok = elso.trim().split("x");
            int sorok = Integer.parseInt(darabok[0]);
            int oszlopok = Integer.parseInt(darabok[1]);
            Tabla tabla = new Tabla(sorok, oszlopok);
            for (int i = 0; i < sorok; i++) {
                String sor = br.readLine();
                if (sor == null) break;
                sor = sor.trim();
                for (int j = 0; j < Math.min(oszlopok, sor.length()); j++) {
                    char ch = sor.charAt(j);
                    if (ch == 'X' || ch == 'O' || ch == '.') {
                        tabla.lerak(i, j, ch);
                    }
                }
            }
            return tabla;
        } catch (IOException | NumberFormatException e) {
            System.err.println("Hiba a pálya betöltésekor: " + e.getMessage());
            return new Tabla(alapSor, alapOszlop);
        }
    }

    public void ment(String fajlNev, Tabla tabla) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fajlNev))) {
            bw.write(tabla.getSorok() + "x" + tabla.getOszlopok());
            bw.newLine();
            for (int i = 0; i < tabla.getSorok(); i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < tabla.getOszlopok(); j++) {
                    sb.append(tabla.getMezo(i, j));
                }
                bw.write(sb.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Hiba a pálya mentésekor: " + e.getMessage());
        }
    }
}
