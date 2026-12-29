import java.time.LocalDate;
import java.time.LocalDateTime;

public class Klient extends Uzytkownik {
    private String email;
    private String nrTelefonu;
    private boolean zapisDoNewslettera;
    private LocalDate dataUrodzenia;

    public Klient(String email, String nrTelefonu, boolean zapisDoNewslettera, LocalDate dataUrodzenia) {
        this.email = email;
        this.nrTelefonu = nrTelefonu;
        this.zapisDoNewslettera = zapisDoNewslettera;
        this.dataUrodzenia = dataUrodzenia;
    }

    public void historia() {

    }

    public void dolaczDoMisji() {

    }

    public void dostepneNagrody() {

    }
}
