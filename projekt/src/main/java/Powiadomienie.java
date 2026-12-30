import java.time.LocalDate;

public class Powiadomienie {

    private String tresc;
    private LocalDate data;
    private boolean przeczytane;

    public Powiadomienie(String tresc, LocalDate data) {
        this.tresc = tresc;
        this.data = data;
        this.przeczytane = false;
    }

    public void oznaczJakoPrzeczytane() {
        przeczytane = true;
    }

    public String getTresc() {
        return tresc;
    }

    public LocalDate getData() {
        return data;
    }

    public boolean isPrzeczytane() {
        return przeczytane;
    }
}