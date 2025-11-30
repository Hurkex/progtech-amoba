
package hu.progtech.amoba;

public class Tabla {
    private final int sorok;
    private final int oszlopok;
    private final char[][] mezok;

    public Tabla(int sorok, int oszlopok) {
        this.sorok = sorok;
        this.oszlopok = oszlopok;
        this.mezok = new char[sorok][oszlopok];
        for (int i = 0; i < sorok; i++) {
            for (int j = 0; j < oszlopok; j++) {
                mezok[i][j] = '.';
            }
        }
    }

    public int getSorok() {
        return sorok;
    }

    public int getOszlopok() {
        return oszlopok;
    }

    public char getMezo(int sor, int oszlop) {
        return mezok[sor][oszlop];
    }

    public boolean mezoUres(int sor, int oszlop) {
        return mezok[sor][oszlop] == '.';
    }

    public void lerak(int sor, int oszlop, char jel) {
        mezok[sor][oszlop] = jel;
    }

    public boolean teleVan() {
        for (int i = 0; i < sorok; i++) {
            for (int j = 0; j < oszlopok; j++) {
                if (mezok[i][j] == '.') {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean ervenyesLepes(int sor, int oszlop) {
        if (sor < 0 || sor >= sorok || oszlop < 0 || oszlop >= oszlopok) {
            return false;
        }
        if (!mezoUres(sor, oszlop)) {
            return false;
        }

        if (uresTabla()) {
            return true;
        }

        for (int ds = -1; ds <= 1; ds++) {
            for (int dof = -1; dof <= 1; dof++) {
                if (ds == 0 && dof == 0) continue;
                int ns = sor + ds;
                int no = oszlop + dof;
                if (ns >= 0 && ns < sorok && no >= 0 && no < oszlopok) {
                    if (mezok[ns][no] != '.') {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean uresTabla() {
        for (int i = 0; i < sorok; i++) {
            for (int j = 0; j < oszlopok; j++) {
                if (mezok[i][j] != '.') {
                    return false;
                }
            }
        }
        return true;
    }

    public void kirajzol() {
        System.out.print("   ");
        for (int j = 0; j < oszlopok; j++) {
            char betu = (char) ('a' + j);
            System.out.print(betu + " ");
        }
        System.out.println();
        for (int i = 0; i < sorok; i++) {
            if (i + 1 < 10) {
                System.out.print(" " + (i + 1) + " ");
            } else {
                System.out.print((i + 1) + " ");
            }
            for (int j = 0; j < oszlopok; j++) {
                System.out.print(mezok[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean vanGyoztes(char jel) {
        int kell = 5;

        for (int i = 0; i < sorok; i++) {
            int folytonos = 0;
            for (int j = 0; j < oszlopok; j++) {
                if (mezok[i][j] == jel) {
                    folytonos++;
                    if (folytonos >= kell) return true;
                } else {
                    folytonos = 0;
                }
            }
        }

        for (int j = 0; j < oszlopok; j++) {
            int folytonos = 0;
            for (int i = 0; i < sorok; i++) {
                if (mezok[i][j] == jel) {
                    folytonos++;
                    if (folytonos >= kell) return true;
                } else {
                    folytonos = 0;
                }
            }
        }

        for (int i = 0; i <= sorok - kell; i++) {
            for (int j = 0; j <= oszlopok - kell; j++) {
                int folytonos = 0;
                for (int k = 0; k < kell; k++) {
                    if (mezok[i + k][j + k] == jel) {
                        folytonos++;
                        if (folytonos >= kell) return true;
                    } else {
                        folytonos = 0;
                    }
                }
            }
        }

        for (int i = 0; i <= sorok - kell; i++) {
            for (int j = kell - 1; j < oszlopok; j++) {
                int folytonos = 0;
                for (int k = 0; k < kell; k++) {
                    if (mezok[i + k][j - k] == jel) {
                        folytonos++;
                        if (folytonos >= kell) return true;
                    } else {
                        folytonos = 0;
                    }
                }
            }
        }

        return false;
    }
}
