package agh.po.symulator;

import junit.framework.TestCase;

public class SilnikTest extends TestCase {

    public void testUruchom() throws IllegalAccessException {
        Silnik silnik = new Silnik(7000);
        silnik.uruchom();
        silnik.zwiekszObroty(1000);
        assertEquals(2000, silnik.obroty);

        silnik.zwiekszObroty(8000);
        assertEquals(7000, silnik.obroty);

        silnik.zmniejszObroty(8000);
        assertEquals(0, silnik.obroty);
    }

    public void testZatrzymaj() {
    }

    public void testZwiekszObroty() {
    }

    public void testZmniejszObroty() {
    }

    public void testSprawdzObroty() {
    }
}