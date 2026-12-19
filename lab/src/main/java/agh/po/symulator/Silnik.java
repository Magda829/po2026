package agh.po.symulator;

public class Silnik extends Komponent {
    protected int maxObroty;
    protected int obroty;

    public Silnik() {
        super();
        maxObroty = 8000;
    }

    public Silnik(int maxObroty) throws IllegalAccessException {
        this.maxObroty = maxObroty;
        this.obroty = obroty;
        if (maxObroty < 0) {
            throw new IllegalAccessException("Max obroty nie moga byc ujemne");
        }
    }

    public void uruchom() {
        obroty = 1000;
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    public int getObroty() {
        return obroty;
    }

    public void zwiekszObroty(int przyrost) throws IllegalAccessException {
        sprawdzObroty(przyrost);
        int delta = obroty + przyrost;
        if (delta > maxObroty) {
            delta = maxObroty;
        }
        obroty = delta;
    }

    public void zmniejszObroty(int spadek) throws IllegalAccessException {
        sprawdzObroty(spadek);
        int delta = obroty - spadek;
        if (delta < 0) {
            delta = 0;
        }
        obroty = delta;
    }

    public void sprawdzObroty(int przyrost) throws IllegalAccessException {
        if (przyrost <= 0) {
            throw new IllegalAccessException("Musi byc dodatnia");
        }
    }
}

