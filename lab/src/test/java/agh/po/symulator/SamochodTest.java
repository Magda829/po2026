package agh.po.symulator;

import junit.framework.TestCase;

public class SamochodTest extends TestCase {

    public void testMain() throws Exception {
        Samochod samochod = new Samochod();

        samochod.wlacz();
        samochod.skrzynia.iloscBiegow = 6;
        samochod.skrzynia.sprzeglo.wcisnij();
        samochod.skrzynia.zwiekszBieg();
        samochod.skrzynia.zmniejszBieg();
        samochod.skrzynia.sprzeglo.zwolnij();
    }
}