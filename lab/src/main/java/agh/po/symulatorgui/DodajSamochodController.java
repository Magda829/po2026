package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {
    public TextField modelTextField;
    public TextField numberTextField;
    public ComboBox engineComboBox;
    public ComboBox gearComboBox;
    public Button confirmButton;
    public Button cancelButton;

    public void setMainController(SamochodController samochodController) {

    }

    public enum RodzajSilnika {
        BENZYNOWY("Benzynowy 1.6", 120, 6000, 6500),
        DIESEL("Diesel 2.0 TDI", 165, 9500, 4500);
        private final String nazwa;
        private final int waga;
        private final double cena;
        private final int maxObroty;
        RodzajSilnika(String nazwa, int waga, double cena, int maxObroty) {
            this.nazwa = nazwa; this.waga = waga;
            this.cena = cena; this.maxObroty = maxObroty;
        }
        public Silnik utworz() {
            return new Silnik(nazwa, waga, cena, maxObroty);
        }
        @Override public String toString() {
            return nazwa;
        }
    }


    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        if (model.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Podaj model").showAndWait();
            return;
        }
        Silnik silnik = engineComboBox.getValue().utworz();
        Samochod nowy = new Samochod(model, silnik);
        mainController.dodajSamochod(nowy);
        ((Stage) confirmButton.getScene().getWindow()).close();
    }



    public void onCancelButton() {

    }

}