import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Kampania {

    private String nazwa;
    private LocalDate poczatek;
    private LocalDate koniec;
    private List<Misja> misje;

    public Kampania(String nazwa, LocalDate poczatek,
                    LocalDate koniec) {

        if (koniec.isBefore(poczatek)) {
            throw new IllegalArgumentException(
                    "Nieprawidlowy termin kampanii");
        }

        this.nazwa = nazwa;
        this.poczatek = poczatek;
        this.koniec = koniec;
        this.misje = new ArrayList<>();
    }

    public boolean czyAktywna(LocalDate dzis) {
        return !dzis.isBefore(poczatek)
                && !dzis.isAfter(koniec);
    }

    public void dodajMisje(Misja misja) {
        misja.przypiszDo(this);
        misje.add(misja);
    }

    public String getNazwa() {
        return nazwa;
    }

    public LocalDate getPoczatek() {
        return poczatek;
    }

    public LocalDate getKoniec() {
        return koniec;
    }

    public List<Misja> getMisje() {
        return List.copyOf(misje);
    }
}