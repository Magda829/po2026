import java.time.LocalDate;

public class PostepMisji {

    private int wynik;
    private LocalDate ostatniaAkcja;
    private boolean premiaPrzyznana;
    private Misja misja;
    private int waznoscDni;

    public PostepMisji(Misja misja, int waznoscDni) {

        if (waznoscDni < 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa waznosc punktow");
        }

        this.misja = misja;
        this.waznoscDni = waznoscDni;
        this.wynik = 0;
        this.premiaPrzyznana = false;
    }

    public void zarejestrujAkcje(int ilosc, LocalDate dzis) {

        if (ilosc < 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowa liczba akcji");
        }

        if (ilosc == 0 || premiaPrzyznana
                || !czyAktywna(dzis)) {
            return;
        }

        wynik += ilosc;
        ostatniaAkcja = dzis;
    }

    public boolean sprawdzIPrzyznaj(
            KartaLojalnosciowa karta, LocalDate dzis) {

        if (premiaPrzyznana || !czyAktywna(dzis)
                || !misja.czySpelniona(wynik)) {
            return false;
        }

        karta.dodajPunkty(
                misja.getPremiaPkt(),
                misja.getPremiaExp(),
                waznoscDni,
                dzis,
                "Ukonczenie misji: " + misja.getNazwa()
        );

        premiaPrzyznana = true;

        return true;
    }

    private boolean czyAktywna(LocalDate dzis) {
        return misja.getKampania() != null
                && misja.getKampania().czyAktywna(dzis);
    }

    public int getWynik() {
        return wynik;
    }

    public LocalDate getOstatniaAkcja() {
        return ostatniaAkcja;
    }

    public boolean isPremiaPrzyznana() {
        return premiaPrzyznana;
    }

    public Misja getMisja() {
        return misja;
    }
}