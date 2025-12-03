package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MIJatekosTest {
 @Test void ures(){MIJatekos mi=new MIJatekos('O','X');Tabla t=new Tabla(5,5);Koordinata k=mi.kovetkezoLepes(t);assertNotNull(k);} 
 @Test void blokkol(){MIJatekos mi=new MIJatekos('O','X');Tabla t=new Tabla(5,5);for(int i=0;i<4;i++)t.lerak(0,i,'X');Koordinata k=mi.kovetkezoLepes(t);assertEquals(0,k.sor());assertEquals(4,k.oszlop());}
 @Test void tamad(){MIJatekos mi=new MIJatekos('O','X');Tabla t=new Tabla(5,5);for(int i=0;i<3;i++)t.lerak(0,i,'O');Koordinata k=mi.kovetkezoLepes(t);assertEquals(0,k.sor());assertEquals(3,k.oszlop());}
}
