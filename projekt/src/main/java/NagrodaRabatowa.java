public class NagrodaRabatowa extends Nagroda {
    private int wartoscKodu;
    private boolean aktywny;
    private String kod;

    public NagrodaRabatowa(int wartoscKodu, boolean aktywny, String kod) {
        this.wartoscKodu = wartoscKodu;
        this.aktywny = aktywny;
        this.kod = kod;
    }

    public boolean isAktywny() {
        return aktywny;
    }

    public void wykorzystaj(String kod) {
        aktywny = false;
    }
}
