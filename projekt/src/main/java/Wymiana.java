import java.time.LocalDate;

public class Wymiana {

    private Long id;
    private LocalDate data;
    private String wydanyKod;
    private boolean anulowana;
    private Nagroda nagroda;

    public Wymiana(Long id, LocalDate data,
                   Nagroda nagroda, String wydanyKod) {
        this.id = id;
        this.data = data;
        this.nagroda = nagroda;
        this.wydanyKod = wydanyKod;
        this.anulowana = false;
    }

    public void anuluj() {
        anulowana = true;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public String getWydanyKod() {
        return wydanyKod;
    }

    public boolean isAnulowana() {
        return anulowana;
    }

    public Nagroda getNagroda() {
        return nagroda;
    }
}