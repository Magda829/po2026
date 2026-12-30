import java.time.LocalDate;

public class PartiaPunktow {

    private int startIlosc;
    private int pozostalo;
    private LocalDate terminWaznosci;

    public PartiaPunktow(int startIlosc,
                         LocalDate terminWaznosci) {

        if (startIlosc < 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba punktow");
        }

        this.startIlosc = startIlosc;
        this.pozostalo = startIlosc;
        this.terminWaznosci = terminWaznosci;
    }

    public int pobierz(int ilosc) {

        if (ilosc < 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba punktow");
        }

        int pobrano = Math.min(ilosc, pozostalo);

        pozostalo -= pobrano;

        return pobrano;
    }

    public boolean czyWygasla(LocalDate dzis) {
        return dzis.isAfter(terminWaznosci);
    }

    public boolean wygasaZa(int dni, LocalDate dzis) {
        return dni >= 0
                && pozostalo > 0
                && terminWaznosci.equals(dzis.plusDays(dni));
    }

    public int getStartIlosc() {
        return startIlosc;
    }

    public int getPozostalo() {
        return pozostalo;
    }

    public LocalDate getTerminWaznosci() {
        return terminWaznosci;
    }
}