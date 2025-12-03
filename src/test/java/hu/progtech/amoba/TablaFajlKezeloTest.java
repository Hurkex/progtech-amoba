package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;

public class TablaFajlKezeloTest {
 @Test void mentesBetoltes(){TablaFajlKezelo k=new TablaFajlKezelo();Tabla t=new Tabla(5,5);t.lerak(2,2,'X');k.ment("tesztpalya.txt",t);Tabla b=k.betoltVagyUres("tesztpalya.txt",5,5);assertEquals('X',b.getMezo(2,2));new File("tesztpalya.txt").delete();}
}
