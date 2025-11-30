
package hu.progtech.amoba;

import java.util.List;
import java.util.Scanner;

public class Jatek {
    private static final int ALAP_MERET = 10;
    private final Scanner beolvaso = new Scanner(System.in);
    private final HighScoreDao highScoreDao = new HighScoreDao();
    private final TablaFajlKezelo tablaFajlKezelo = new TablaFajlKezelo();

    private Tabla tabla;
    private MIJatekos mi;
    private String jatekosNev;
    private final char emberJel = 'X';
    private final char miJel = 'O';

    public void indit() {
        System.out.println("Amőba NxM játék (5 egy sorban nyer).");
        System.out.print("Add meg a neved: ");
        jatekosNev = beolvaso.nextLine().trim();
        if (jatekosNev.isEmpty()) {
            jatekosNev = "Ismeretlen";
        }

        int sorok = ALAP_MERET;
        int oszlopok = ALAP_MERET;
        System.out.print("Add meg a tábla méretét (sor oszlop, pl. 10 10, Enter = 10 10): ");
        String meretSor = beolvaso.nextLine().trim();
        if (!meretSor.isEmpty()) {
            String[] reszek = meretSor.split("\\s+");
            if (reszek.length >= 2) {
                try {
                    sorok = Integer.parseInt(reszek[0]);
                    oszlopok = Integer.parseInt(reszek[1]);
                    if (sorok < 5 || oszlopok < 5) {
                        System.out.println("Minimum 5x5 kell, 10x10-re állítva.");
                        sorok = oszlopok = ALAP_MERET;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Érvénytelen szám, 10x10 lesz.");
                    sorok = oszlopok = ALAP_MERET;
                }
            }
        }

        System.out.println("Meglévő pálya betöltése? (palya.txt) [i/n]: ");
        String valasz = beolvaso.nextLine().trim().toLowerCase();
        if (valasz.startsWith("i")) {
            tabla = tablaFajlKezelo.betoltVagyUres("palya.txt", sorok, oszlopok);
        } else {
            tabla = new Tabla(sorok, oszlopok);
        }

        mi = new MIJatekos(miJel, emberJel);

        jatekCiklus();

        System.out.println("High score tábla:");
        List<JatekosEredmeny> eredmenyek = highScoreDao.osszesEredmeny();
        for (JatekosEredmeny je : eredmenyek) {
            System.out.printf("%-20s %3d nyerés%n", je.nev(), je.nyeresekSzama());
        }
    }

    private void jatekCiklus() {
        boolean emberKovetkezik = true;

        while (true) {
            tabla.kirajzol();

            if (emberKovetkezik) {
                System.out.print("Lépésed (pl. b3 vagy 'ment' a mentéshez): ");
                String bemenet = beolvaso.nextLine().trim().toLowerCase();

                if (bemenet.equals("ment")) {
                    tablaFajlKezelo.ment("palya.txt", tabla);
                    System.out.println("Pálya elmentve (palya.txt).");
                    continue;
                }

                if (bemenet.length() < 2) {
                    System.out.println("Érvénytelen formátum.");
                    continue;
                }

                char oszlopBetu = bemenet.charAt(0);
                if (oszlopBetu < 'a' || oszlopBetu >= 'a' + tabla.getOszlopok()) {
                    System.out.println("Érvénytelen oszlop.");
                    continue;
                }
                int oszlop = oszlopBetu - 'a';

                int sor;
                try {
                    sor = Integer.parseInt(bemenet.substring(1)) - 1;
                } catch (NumberFormatException e) {
                    System.out.println("Érvénytelen sor.");
                    continue;
                }

                if (sor < 0 || sor >= tabla.getSorok()) {
                    System.out.println("Érvénytelen sor.");
                    continue;
                }

                if (!tabla.mezoUres(sor, oszlop)) {
                    System.out.println("Foglalt mező.");
                    continue;
                }
                if (!tabla.ervenyesLepes(sor, oszlop)) {
                    System.out.println("Nem csatlakozik már lerakott mezőhöz (legalább diagonálisan kell).");
                    continue;
                }

                tabla.lerak(sor, oszlop, emberJel);

                if (tabla.vanGyoztes(emberJel)) {
                    tabla.kirajzol();
                    System.out.println("Nyertél, " + jatekosNev + "!");
                    highScoreDao.hozzaadVagyNovel(jatekosNev);
                    break;
                }
                if (tabla.teleVan()) {
                    tabla.kirajzol();
                    System.out.println("Döntetlen, betelt a tábla.");
                    break;
                }

                emberKovetkezik = false;
            } else {
                System.out.println("Gép gondolkodik...");
                Koordinata lepes = mi.kovetkezoLepes(tabla);
                if (lepes == null) {
                    System.out.println("A gép nem tud lépni. Döntetlen.");
                    break;
                }
                tabla.lerak(lepes.sor(), lepes.oszlop(), miJel);
                System.out.println("Gép lépése: " + (char) ('a' + lepes.oszlop()) + (lepes.sor() + 1));

                if (tabla.vanGyoztes(miJel)) {
                    tabla.kirajzol();
                    System.out.println("A gép nyert.");
                    break;
                }
                if (tabla.teleVan()) {
                    tabla.kirajzol();
                    System.out.println("Döntetlen, betelt a tábla.");
                    break;
                }

                emberKovetkezik = true;
            }
        }
    }
}
