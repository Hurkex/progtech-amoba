package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HighScoreDaoTest {
 @Test void hozzaad(){HighScoreDao d=new HighScoreDao();d.hozzaadVagyNovel("TesztNev");d.hozzaadVagyNovel("TesztNev");var l=d.osszesEredmeny();assertTrue(l.stream().anyMatch(e->e.nev().equals("TesztNev") && e.nyeresekSzama()>=2));}
}
