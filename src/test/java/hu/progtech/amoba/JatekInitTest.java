package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JatekInitTest {
    @Test
    void jatekInicializalhato() {
        Jatek j = new Jatek();
        assertNotNull(j);
    }
}
