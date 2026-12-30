package gui;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import app.Uzytkownik;

public class SignInController {

    public TextField loginTextField;
    public TextField passwordTextField;
    public Button nextButton;

    private String login;
    private String haslo;

    public void onNextButton() {
        login = loginTextField.getText();
        haslo = passwordTextField.getText();
        Uzytkownik uzytkownik = new Uzytkownik(login, haslo);
        uzytkownik.sprawdzDane(login, haslo);
    }
}
