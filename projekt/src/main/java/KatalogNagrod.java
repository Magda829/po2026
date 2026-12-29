import java.util.List;

public class KatalogNagrod {
    private List<Nagroda> nagrody;

    public KatalogNagrod(List<Nagroda> nagrody) {
        this.nagrody = nagrody;
    }

    public void dodaj(Nagroda nagroda) {
        nagrody.add(nagroda);
    }

    public void wyfocaj(Nagroda nagroda) {
        nagrody.remove(nagroda);
    }
}
