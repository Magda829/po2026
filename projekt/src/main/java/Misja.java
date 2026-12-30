public class Misja {

    private String nazwa;
    private TypMisji typ;
    private int cel;
    private String marka;
    private int premiaPkt;
    private int premiaExp;
    private Kampania kampania;

    public Misja(String nazwa, TypMisji typ,
                 int cel, String marka,
                 int premiaPkt, int premiaExp) {

        if (cel <= 0 || premiaPkt < 0 || premiaExp < 0) {
            throw new IllegalArgumentException(
                    "Nieprawidlowe parametry misji");
        }

        if (typ == TypMisji.ZAKUPY_MARKA
                && (marka == null || marka.isBlank())) {
            throw new IllegalArgumentException(
                    "Nie podano marki");
        }

        this.nazwa = nazwa;
        this.typ = typ;
        this.cel = cel;
        this.marka = marka;
        this.premiaPkt = premiaPkt;
        this.premiaExp = premiaExp;
    }

    public boolean czySpelniona(int wynik) {
        return wynik >= cel;
    }

    void przypiszDo(Kampania kampania) {

        if (this.kampania != null) {
            throw new IllegalStateException(
                    "Misja nalezy juz do kampanii");
        }

        this.kampania = kampania;
    }

    public String getNazwa() {
        return nazwa;
    }

    public TypMisji getTyp() {
        return typ;
    }

    public int getCel() {
        return cel;
    }

    public String getMarka() {
        return marka;
    }

    public int getPremiaPkt() {
        return premiaPkt;
    }

    public int getPremiaExp() {
        return premiaExp;
    }

    public Kampania getKampania() {
        return kampania;
    }
}