package agh.po.symulator;

import junit.framework.TestCase;
public class PozycjaTest extends TestCase {

    public void testPrzemiesc1() {
        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(10.0, 0.0);
        pozycja.przemiesc(1.0, 4, cel);
        assertEquals(4.0, pozycja.getX(), 0.001);
        assertEquals(0.0, pozycja.getY(), 0.001);
    }

    public void testPrzemiesc2() {
        Pozycja pozycja = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);
        pozycja.przemiesc(1.0, 5, cel);
        assertEquals(3.0, pozycja.getX(), 0.001);
        assertEquals(4.0, pozycja.getY(), 0.001);
    }
}