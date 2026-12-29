public class Nagroda {
    private long id;
    private String nazwa;
    private int koszt;
    private boolean dostepny;
    //private Poziom wymaganyPoziom;

    public Nagroda(long id, String nazwa, int koszt, boolean dostepny) { // Poziom wymaganyPoziom
        this.id = id;
        this.nazwa = nazwa;
        this.koszt = koszt;
        this.dostepny = dostepny;
        // this.wymaganyPoziom = wymaganyPoziom;
    }

    public Nagroda() {

    }

    public boolean getDostepnosc() {
        return dostepny;
    }

    public void wydaj() {

    }

    public void zwroc() {

    }

}
