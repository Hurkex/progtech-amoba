
package hu.progtech.amoba;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TablaTest {

    @Test
    void uresTablaNincsGyoztes() {
        Tabla tabla = new Tabla(10, 10);
        assertFalse(tabla.vanGyoztes('X'));
        assertFalse(tabla.vanGyoztes('O'));
    }

    @Test
    void sorbanOtGyozelem() {
        Tabla tabla = new Tabla(10, 10);
        for (int i = 0; i < 5; i++) {
            tabla.lerak(0, i, 'X');
        }
        assertTrue(tabla.vanGyoztes('X'));
    }

    @Test
    void ervenyesLepesCsakCsatlakozoMezore() {
        Tabla tabla = new Tabla(10, 10);
        assertTrue(tabla.ervenyesLepes(5, 5));
        tabla.lerak(5, 5, 'X');
        assertFalse(tabla.ervenyesLepes(0, 0));
        assertTrue(tabla.ervenyesLepes(4, 4));
    }
}
