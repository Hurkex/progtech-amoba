
package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JatekTest {

    @Test
    void letrehozhatoJatekObjektum() {
        Jatek jatek = new Jatek();
        assertNotNull(jatek);
    }
}
