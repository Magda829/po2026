package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    protected int aktualnyBieg;
    protected int iloscBiegow;
    protected double aktualnePrzelozenie;
    Sprzeglo sprzeglo = new Sprzeglo();

    public SkrzyniaBiegow(int aktualnyBieg, int iloscBiegow, int aktualnePrzelozenie) {
        this.aktualnyBieg = aktualnyBieg;
        this.iloscBiegow = iloscBiegow;
        this.aktualnePrzelozenie = aktualnePrzelozenie;
    }

    public SkrzyniaBiegow() {

    }

    public void sprawdzSprzeglo() throws Exception {
        if(sprzeglo.stanSprzegla == false) {
            throw new Exception("Wciśnij sprzęgło przy zmianie biegów");
        }
    }

    public void zwiekszBieg() throws Exception {
        sprawdzSprzeglo();
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception {
        sprawdzSprzeglo();
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
        };
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}

