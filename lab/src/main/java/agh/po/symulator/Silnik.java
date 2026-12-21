package agh.po.symulator;

public class Silnik extends Komponent {
    protected int maxObroty;
    protected int obroty;
    protected boolean stanSilnika;
    protected String stan;

    public Silnik() {
        super();
        maxObroty = 5000;
    }

    public Silnik(int maxObroty) throws IllegalAccessException {
        this.maxObroty = maxObroty;
        this.obroty = obroty;
        if (maxObroty < 0) {
            throw new IllegalAccessException("Max obroty nie moga byc ujemne");
        }
    }

    public Silnik(String nazwa, int waga, double cena, int maxObroty) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }

    public void uruchom() {
        obroty = 800;
        stanSilnika = true;
    }

    public void zatrzymaj() {
        obroty = 0;
        stanSilnika = false;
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
        if (stanSilnika == true && obroty == 800) {
            delta = 800;
        } else if (delta < 0) {
            delta = 0;
        }
        obroty = delta;
    }

    public void sprawdzObroty(int przyrost) throws IllegalAccessException {
        if (przyrost <= 0) {
            throw new IllegalAccessException("Musi byc dodatnia");
        }
    }

    public boolean getStan() {
        return stanSilnika;
    }

    public String czyWlaczony() {
        if (getStan()) {
            stan = "Włączony";
        } else {
            stan = "Wyłączony";
        }
        return stan;
    }
}

