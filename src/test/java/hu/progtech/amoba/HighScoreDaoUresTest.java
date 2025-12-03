package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HighScoreDaoUresTest {

    @Test
    void uresListaIsLekerdezheto() {
        HighScoreDao dao = new HighScoreDao();
        var lista = dao.osszesEredmeny();
        assertNotNull(lista);
    }
}
