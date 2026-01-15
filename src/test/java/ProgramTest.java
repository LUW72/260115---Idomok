

import hu.szamalk.FaIdomok;
import hu.szamalk.idomok.FaIdom;
import hu.szamalk.idomok.Gomb;
import hu.szamalk.idomok.Hasab;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProgramTest {
    FaIdomok program;
    @BeforeEach
    void programIni(){
        Class<?> clazz = FaIdomok.class;
        String pkg = clazz.getPackageName();
        assertEquals("hu.szamalk", pkg, "a csomag 'hu.szamalk' legyen.");

        program = new FaIdomok();
        program.ujIdom(new Gomb(1));
        program.ujIdom(new Hasab(1,1,1));
    }

    @Test
    void testLista(){
        ArrayList<FaIdom> lista = program.getIdomok();
        Assertions.assertEquals(2, lista.size());

        lista.add(new Gomb(1));
        Assertions.assertEquals(2, program.getIdomok().size());
    }

    @Test
    void testSzamolasok(){
        Assertions.assertEquals(4.16, program.osszSuly(), 0.01);
        Assertions.assertEquals(3.36, program.osszGombSuly(), 0.01);

        Hasab hasab = new Hasab(1.0, 1.0, 1.0);
        Assertions.assertEquals(hasab.terfogat(), program.minV().terfogat());
        Gomb gomb = new Gomb(1.0);
        Assertions.assertEquals(gomb.terfogat(), program.maxV().terfogat());
    }
}