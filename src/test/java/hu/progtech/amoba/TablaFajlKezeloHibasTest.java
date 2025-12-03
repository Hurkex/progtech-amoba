package hu.progtech.amoba;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.FileWriter;

public class TablaFajlKezeloHibasTest {

    @Test
    void hibasFajlEsetenUjTablaJonLetre() throws Exception {
        try(FileWriter fw=new FileWriter("rossz.txt")){
            fw.write("nemjo");
        }
        TablaFajlKezelo k=new TablaFajlKezelo();
        Tabla t=k.betoltVagyUres("rossz.txt",5,5);
        assertEquals(5,t.getSorok());
        assertEquals(5,t.getOszlopok());
    }
}
