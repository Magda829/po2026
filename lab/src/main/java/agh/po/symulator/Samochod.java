package agh.po.symulator;

public class Samochod {
    protected boolean stanWlaczenia;
    protected String nrRejst;
    protected String model;
    protected int maxV;
    protected double predkosc;
    protected double A = 0.01;
    protected int waga;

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

    public Samochod(String model, String nrRejst, int iloscBiegow) throws Exception {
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

    public int getWaga() {
        return this.waga;
    }

    public String getModel() {
        return this.model;
    }

    public String getNumber() {
        return this.nrRejst;
    }

    public double getAktPredkosc() {
        predkosc = A * skrzynia.aktualnyBieg * getSilnik().obroty;
        return predkosc;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return this.skrzynia;
    }

    public Silnik getSilnik() {
        return this.silnik;
    }

    public Pozycja getPozycja() {
        return this.pozycja;
    }

    @Override
    public String toString() {
        return getModel() + " " + getNumber();
    }

    public static void main(String[] args) {
    }

}

