package agh.po.symulator;

public class Samochod {
    protected boolean stanWlaczenia;
    protected String nrRejst;
    protected String model;
    protected int maxV;

    Silnik silnik = new Silnik(8000);
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();
    Pozycja pozycja = new Pozycja();
    Sprzeglo sprzeglo = new Sprzeglo();

    public Samochod() throws Exception {
        this("", "", 0);
    }

    public Samochod(int iloscBiegow) throws Exception {
        this("", "", iloscBiegow);
    }

    public Samochod(String nrRejst, String model, int iloscBiegow) throws Exception {
        this.model = model;
        this.nrRejst = nrRejst;
        silnik = new Silnik();
        skrzynia = new SkrzyniaBiegow(0, iloscBiegow, 0);
        pozycja = new Pozycja();
        sprzeglo = new Sprzeglo();
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.aktualnyBieg = 0;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return this.skrzynia;
    }

    public Silnik getSilnik() {
        return this.silnik;
    }

    public static void main(String[] args) {
    }

}

