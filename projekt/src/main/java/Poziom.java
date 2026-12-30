public class Poziom {

    private NazwaPoziomu nazwa;
    private int progExp;
    private double mnoznikPunktow;
    private int stalyRabat;

    public Poziom(NazwaPoziomu nazwa, int progExp,
                  double mnoznikPunktow, int stalyRabat) {
        this.nazwa = nazwa;
        this.progExp = progExp;
        this.mnoznikPunktow = mnoznikPunktow;
        this.stalyRabat = stalyRabat;
    }

    public boolean czySpelniony(int exp) {
        return exp >= progExp;
    }

    public NazwaPoziomu getNazwa() {
        return nazwa;
    }

    public int getProgExp() {
        return progExp;
    }

    public double getMnoznikPunktow() {
        return mnoznikPunktow;
    }

    public int getStalyRabat() {
        return stalyRabat;
    }
}