package agh.po.symulator;

import junit.framework.TestCase;

public class SkrzyniaBiegowTest extends TestCase {

    public void testSprawdzSprzeglo() throws Exception {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 6, 1);
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception expected) {
            assertEquals(0, skrzynia.aktualnyBieg);
            return;
        }
        throw new AssertionError("Zmiana biegu bez sprzegla");
    }

    public void testZwiekszBieg() throws Exception {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0,6,1);
        skrzynia.sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.aktualnyBieg);
    }

    public void testZmniejszBieg() throws Exception {
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0,6,1);
        skrzynia.sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.aktualnyBieg);
    }
}