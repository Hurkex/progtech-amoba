package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MIJatekosPontozasTest {

    @Test
    void miFelismeriAzOtlesreKeszulot() {
        MIJatekos mi = new MIJatekos('O','X');
        Tabla t = new Tabla(10,10);
        for (int i = 0; i < 4; i++) t.lerak(0, i, 'O');
        Koordinata k = mi.kovetkezoLepes(t);
        assertEquals(0, k.sor());
        assertEquals(4, k.oszlop());
    }

    @Test
    void miNyitottHaromraIsReagal() {
        MIJatekos mi = new MIJatekos('O','X');
        Tabla t = new Tabla(10,10);
        t.lerak(5,5,'O');
        t.lerak(5,6,'O');
        t.lerak(5,7,'O');
        Koordinata k = mi.kovetkezoLepes(t);
        assertTrue(k.oszlop()==4 || k.oszlop()==8);
    }
}
