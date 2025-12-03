package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TablaTeleVanTest {

    @Test
    void tablaTeleVan() {
        Tabla t = new Tabla(3,3);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                t.lerak(i,j,'X');
            }
        }
        assertTrue(t.teleVan());
    }
}
