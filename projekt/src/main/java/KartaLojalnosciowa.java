import java.time.LocalDate;

public class KartaLojalnosciowa {
    private String numer;
    private LocalDate dataWydania;
    private Poziom aktPoziom;
    private int exp;
    private int saldo;
    Przelicznik przelicznik;

    public KartaLojalnosciowa(String numer, LocalDate dataWydania, int exp, int saldo, Poziom aktPoziom) {
        this.numer = numer;
        this.dataWydania = dataWydania;
        this.exp = exp;
        this.saldo = saldo;
        this.aktPoziom = aktPoziom;
    }

    public int getSaldo() {
        return saldo;
    }

    public int getExp() {
        return exp;
    }

    public void dodajPunkty(int ilosc, int exp, int waznoscDni,
                            LocalDate dzis, String opis) {
        this.saldo += ilosc;
        this.exp += exp;
    }

    public Poziom getPoziom() {
        return aktPoziom;
    }

    public void naliczZakup(Paragon paragon) {
        saldo += przelicznik.obliczPkt(paragon, aktPoziom);
        exp += przelicznik.obliczExp(paragon);
    }

    public void pobierzPunkty(int punkty) {
        saldo -= punkty;
    }

    public int wygasPunkty() {
        return saldo;
    }

    public int punktyWygasajaceZa(int dni) {
        return saldo;
    }
}
