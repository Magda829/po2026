import java.time.LocalDate;
import java.time.LocalDateTime;

public class Zegar {
    private LocalDateTime aktCzas;

    public void Zegar(LocalDateTime czas) {
        this.aktCzas = czas;
    }

    public void ustawCzas(int rok, int miesiac, int dzien, int godzina, int minuty) {
        aktCzas = LocalDateTime.of(rok, miesiac, dzien, godzina, minuty);
    }

    public LocalDateTime getAktCzas() {
        return aktCzas;
    }
}
