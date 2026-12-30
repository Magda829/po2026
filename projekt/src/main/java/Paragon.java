import java.time.LocalDate;
import java.util.Map;

public class Paragon {

    private String numer;
    private LocalDate data;
    private int kwota;
    private Map<String, Integer> sztukiWgMarki;

    public Paragon(String numer, LocalDate data, int kwota,
                   Map<String, Integer> sztukiWgMarki) {
        this.numer = numer;
        this.data = data;
        this.kwota = kwota;
        this.sztukiWgMarki = Map.copyOf(sztukiWgMarki);
    }

    public int getLiczbaSztuk(String marka) {
        return sztukiWgMarki.getOrDefault(marka, 0);
    }

    public String getNumer() {
        return numer;
    }

    public LocalDate getData() {
        return data;
    }

    public int getKwota() {
        return kwota;
    }

    public Map<String, Integer> getSztukiWgMarki() {
        return sztukiWgMarki;
    }
}