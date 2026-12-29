public class NagrodaRzeczowa extends Nagroda {
    private int dostIlosc;
    Nagroda nagroda;


    public NagrodaRzeczowa(int dostIlosc, Nagroda nagroda) {
        this.dostIlosc = dostIlosc;
        this.nagroda = nagroda;
    }

    public void zmniejszIlosc() {
        dostIlosc--;
    }

}
