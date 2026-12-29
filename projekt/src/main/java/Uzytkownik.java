public class Uzytkownik {
    private long id;
    private String login;
    private String haslo;
    private boolean statusAktywnosci;

    public Uzytkownik(long id, String login, String haslo, boolean statusAktywnosci) {
        this.id = id;
        this.login = login;
        this.haslo = haslo;
        this.statusAktywnosci = statusAktywnosci;
    }

    public Uzytkownik() {}

    public void rejestracja(String login, String haslo) {
        this.login = login;
        this.haslo = haslo;
    }

    public boolean getStatusAktywnosci() {
        return statusAktywnosci;
    }

    public long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getHaslo() {
        return haslo;
    }
}
