import java.math.BigDecimal;
import java.math.RoundingMode;

public class Przelicznik {

    private double pktZaZl;
    private double expZaZl;

    public Przelicznik(double pktZaZl, double expZaZl) {
        this.pktZaZl = pktZaZl;
        this.expZaZl = expZaZl;
    }

    public int obliczPkt(Paragon paragon, Poziom poziom) {
        return BigDecimal.valueOf(paragon.getKwota())
                .multiply(BigDecimal.valueOf(pktZaZl))
                .multiply(BigDecimal.valueOf(poziom.getMnoznikPunktow()))
                .setScale(0, RoundingMode.DOWN)
                .intValueExact();
    }

    public int obliczExp(Paragon paragon) {
        return BigDecimal.valueOf(paragon.getKwota())
                .multiply(BigDecimal.valueOf(expZaZl))
                .setScale(0, RoundingMode.DOWN)
                .intValueExact();
    }

    public double getPktZaZl() {
        return pktZaZl;
    }

    public double getExpZaZl() {
        return expZaZl;
    }
}