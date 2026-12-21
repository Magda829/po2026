package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochod extends Thread {
    protected boolean stanWlaczenia;
    protected String nrRejst;
    protected String model;
    protected int maxV;
    protected double predkosc;
    protected double A = 0.01;
    protected int waga;
    private volatile Pozycja cel;

    Silnik silnik = new Silnik(8000);
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow();
    Pozycja pozycja = new Pozycja();
    Sprzeglo sprzeglo = new Sprzeglo();

    private final List<SamochodListener> listeners = new
            ArrayList<>();
    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l)
    { listeners.remove(l); }
    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public Samochod() throws Exception {
        this("", "", 0);
        setDaemon(true);
        start();

    }

    public Samochod(int iloscBiegow) throws Exception {
        this("", "", iloscBiegow);
        setDaemon(true);
        start();
    }

    public Samochod(String model, String nrRejst, int iloscBiegow, silnik silnik) throws Exception {
        this.model = model;
        this.nrRejst = nrRejst;
        this.silnik = silnik;
        skrzynia = new SkrzyniaBiegow(0, iloscBiegow, 0);
        pozycja = new Pozycja();
        sprzeglo = new Sprzeglo();
        setDaemon(true);
        start();
    }

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.aktualnyBieg = 0;
        notifyListeners();
    }


    public void zmniejszObroty(int zmiana) throws Exception {
        silnik.zmniejszObroty(zmiana);
        notifyListeners();
    }

    public void zwiekszObroty(int zmiana) throws Exception {
        silnik.zwiekszObroty(zmiana);
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void wcisnij() {
        skrzynia.sprzeglo.wcisnij();
        notifyListeners();
    }

    public void zwolnij() {
        skrzynia.sprzeglo.zwolnij();
        notifyListeners();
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

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa.x, docelowa.y)) {
                pozycja.przemiesc(dt, getAktPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }


}

