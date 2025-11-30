
package hu.progtech.amoba;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MIJatekos {
    private final char sajatJel;
    private final char ellenfelJel;
    private final Random veletlen = new Random();

    public MIJatekos(char sajatJel, char ellenfelJel) {
        this.sajatJel = sajatJel;
        this.ellenfelJel = ellenfelJel;
    }

    public Koordinata kovetkezoLepes(Tabla tabla) {
        int sorok = tabla.getSorok();
        int oszlopok = tabla.getOszlopok();
        int legjobbPont = Integer.MIN_VALUE;
        List<Koordinata> jeloltek = new ArrayList<>();

        for (int s = 0; s < sorok; s++) {
            for (int o = 0; o < oszlopok; o++) {
                if (tabla.mezoUres(s, o) && tabla.ervenyesLepes(s, o)) {
                    int pont = ertekeldMezo(tabla, s, o);
                    if (pont > legjobbPont) {
                        legjobbPont = pont;
                        jeloltek.clear();
                        jeloltek.add(new Koordinata(s, o));
                    } else if (pont == legjobbPont) {
                        jeloltek.add(new Koordinata(s, o));
                    }
                }
            }
        }

        if (jeloltek.isEmpty()) {
            for (int s = 0; s < sorok; s++) {
                for (int o = 0; o < oszlopok; o++) {
                    if (tabla.mezoUres(s, o)) {
                        jeloltek.add(new Koordinata(s, o));
                    }
                }
            }
        }

        if (jeloltek.isEmpty()) return null;

        return jeloltek.get(veletlen.nextInt(jeloltek.size()));
    }

    private int ertekeldMezo(Tabla tabla, int sor, int oszlop) {
        int tamado = ertekeldIranyok(tabla, sor, oszlop, sajatJel);
        int vedekezo = ertekeldIranyok(tabla, sor, oszlop, ellenfelJel) * 2;
        return tamado + vedekezo;
    }

    private int ertekeldIranyok(Tabla tabla, int sor, int oszlop, char jel) {
        int[][] iranyok = {{1,0},{0,1},{1,1},{1,-1}};
        int ossz = 0;
        for (int[] irany : iranyok) {
            ossz += ertekeldEgyIrany(tabla, sor, oszlop, jel, irany[0], irany[1]);
        }
        return ossz;
    }

    private int ertekeldEgyIrany(Tabla tabla, int sor, int oszlop, char jel, int ds, int dof) {
        int sorok = tabla.getSorok();
        int oszlopok = tabla.getOszlopok();
        int egyVonalban = 1;
        int nyitottVeg = 0;

        int r = sor - ds;
        int c = oszlop - dof;
        while (r >= 0 && r < sorok && c >= 0 && c < oszlopok) {
            char mezo = tabla.getMezo(r, c);
            if (mezo == jel) {
                egyVonalban++;
                r -= ds;
                c -= dof;
            } else {
                if (mezo == '.') nyitottVeg++;
                break;
            }
        }

        r = sor + ds;
        c = oszlop + dof;
        while (r >= 0 && r < sorok && c >= 0 && c < oszlopok) {
            char mezo = tabla.getMezo(r, c);
            if (mezo == jel) {
                egyVonalban++;
                r += ds;
                c += dof;
            } else {
                if (mezo == '.') nyitottVeg++;
                break;
            }
        }

        if (egyVonalban >= 5) return 100000;
        if (egyVonalban == 4 && nyitottVeg > 0) return 10000;
        if (egyVonalban == 3 && nyitottVeg > 0) return 1000;
        if (egyVonalban == 2 && nyitottVeg > 0) return 100;
        if (egyVonalban == 1 && nyitottVeg > 0) return 10;
        return 0;
    }
}
