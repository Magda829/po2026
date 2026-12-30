import java.time.LocalDate;

public class OperacjaPunktowa {

    private Long id;
    private LocalDate data;
    private int zmianaPkt;
    private int zmianaExp;
    private String opis;

    public OperacjaPunktowa(Long id, LocalDate data,
                            int zmianaPkt, int zmianaExp,
                            String opis) {
        this.id = id;
        this.data = data;
        this.zmianaPkt = zmianaPkt;
        this.zmianaExp = zmianaExp;
        this.opis = opis;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public int getZmianaPkt() {
        return zmianaPkt;
    }

    public int getZmianaExp() {
        return zmianaExp;
    }

    public String getOpis() {
        return opis;
    }
}