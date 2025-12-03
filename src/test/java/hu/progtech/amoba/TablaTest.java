package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TablaTest {
 @Test void uresTabla(){Tabla t=new Tabla(5,5);assertTrue(t.mezoUres(0,0));assertFalse(t.teleVan());}
 @Test void lerakas(){Tabla t=new Tabla(5,5);t.lerak(1,1,'X');assertEquals('X',t.getMezo(1,1));}
 @Test void ervenyesElso(){Tabla t=new Tabla(5,5);assertTrue(t.ervenyesLepes(0,0));}
 @Test void nemCsatlakozo(){Tabla t=new Tabla(5,5);t.lerak(2,2,'X');assertFalse(t.ervenyesLepes(0,0));}
 @Test void vizszintes(){Tabla t=new Tabla(5,5);for(int i=0;i<5;i++)t.lerak(0,i,'X');assertTrue(t.vanGyoztes('X'));}
 @Test void fuggoleges(){Tabla t=new Tabla(5,5);for(int i=0;i<5;i++)t.lerak(i,0,'O');assertTrue(t.vanGyoztes('O'));}
 @Test void atlo(){Tabla t=new Tabla(5,5);for(int i=0;i<5;i++)t.lerak(i,i,'O');assertTrue(t.vanGyoztes('O'));}
}
