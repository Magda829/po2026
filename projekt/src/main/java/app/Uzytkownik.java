package app;

import java.util.HashMap;

public class Uzytkownik {
    private long id;
    private String login;
    private String haslo;
    private boolean statusAktywnosci;
    HashMap<String, String> daneLogowania = new HashMap<String, String>();

    public void setDaneLogowania() {
        daneLogowania.put("Ania", "123");
        daneLogowania.put("Kasia", "123");
        daneLogowania.put("Marek", "kot");
    }

    public Uzytkownik(long id, String login, String haslo, boolean statusAktywnosci) {
        this.id = id;
        this.login = login;
        this.haslo = haslo;
        this.statusAktywnosci = statusAktywnosci;
    }

    public Uzytkownik() {}

    public Uzytkownik(String login, String haslo) {
        this.login = login;
        this.haslo = haslo;
    }

    public void sprawdzDane(String login, String haslo) {
        setDaneLogowania();
        String poprawneHaslo = daneLogowania.get(login);
        if (haslo.equals(poprawneHaslo)) {
            System.out.println("Logowanie udane");
        } else {
            System.out.println("Logowanie nie udane");
        }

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
