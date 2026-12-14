package agh.po.symulatorgui;
import agh.po.symulator.Samochod;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import agh.po.symulator.Komponent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javax.swing.text.html.ImageView;
import java.awt.*;

public class SamochodController {
    public TextField gearboxNameField;
    public TextField gearboxPriceField;
    public TextField gearboxWeightField;
    public TextField gearField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField engineNameField;
    public TextField enginePriceField;
    public TextField engineWeightField;
    public TextField rpmField;
    public Button gasUpButton;
    public Button gasDownButton;
    public TextField clutchNameField;
    public TextField clutchPriceField;
    public TextField clutchWeightField;
    public TextField clutchStateField;
    public Button pressClutchButton;
    public Button releaseClutchButton;
    public Button addCarButton;
    public Button removeCarButton;
    public ImageView carImageView;
    public ComboBox carSelectorCombo;
    Samochod samochod;

    private int obroty_zmiana = 500;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();



    @FXML
    public Button startButton;

    @FXML
    private void onStartButton() {
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
    }
    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {

        }
    }
    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {

        }
    }

    @FXML
    private void onPressClutchButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
    }

    @FXML
    private void onGasUpButton() {
        try {
            samochod.getSilnik().zwiekszObroty(obroty_zmiana);
        } catch (Exception e) {

        }
    }

    @FXML
    private void onGasDownButton() {
        try {
            samochod.getSilnik().zwiekszObroty(obroty_zmiana);
        } catch (Exception e) {

        }
    }


}
