package agh.po.symulatorgui;
import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener {

    public Button startButton;
    public Button stopButton;
    public Button Button;
    public TextField carModelTextField;
    public TextField numberTextField;
    public TextField carWeightTextField;
    public TextField speedTextField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField gearboxNameTextField;
    public TextField gearboxPriceTextField;
    public TextField gearboxWeightTextField;
    public TextField gearTextField;
    public Button gasUpButton;
    public Button gasDownButton;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField rpmTextField;
    public Button clutchDownButton;
    public Button clutchUpButton;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchStateTextField;
    public ComboBox carComboBox;
    public Button addNewButton;
    public Button removeButton;
    public ImageView carView;
    public Pane mapPane;
    public TextField StanSamochoduTextField;
    private int obroty_zmiana = 100;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;

    public void onStartButton() {
        if (!samochod.getSilnik().getStan()) {
            samochod.wlacz();
        }
    }

    public void onStopButton() {
        if (samochod.getSilnik().getStan()) {
            samochod.wylacz();
        }
    }
    public void onGasDownButton() {
        try {
            samochod.zmniejszObroty(obroty_zmiana);
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onGasUpButton() {
        try {
            samochod.zwiekszObroty(obroty_zmiana);
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onAddNewButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }


    public void onRemoveButton() {
        try {
            samochody.remove(samochod);
            carComboBox.getSelectionModel().selectNext();
        } catch (Exception e) {
            clear();
        }
    }

    public void onGearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onGearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onClutchUpButton() {
        samochod.zwolnij();
    }

    public void onClutchDownButton() {
        samochod.wcisnij();
    }

    public void onCarComboBox() {
        carComboBox.setOnAction(event -> {
            samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
        });
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    public void initialize() {
        Image img = new Image(getClass().getResource("car.png").toExternalForm());
        carView.setImage(img);
        carView.setTranslateX(0);
        carView.setTranslateY(0);
        try {
            samochody.add(new Samochod("Fiat", "KR 12345", 5, new Silnik()));
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
//        try {
//            samochody.add(new Samochod("Audi", "KR 67890", 6));
//        } catch(Exception e) {
//            pokazBlad(e.getMessage());
//        }
//        try {
//            samochody.add(new Samochod("BMW", "TJE 676767", 6));
//        } catch(Exception e) {
//            pokazBlad(e.getMessage());
//        }
//        try {
//            samochody.add(new Samochod("Ford", "TK 78942", 6));
//        } catch(Exception e) {
//            pokazBlad(e.getMessage());
//        }
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
        refresh();
        carComboBox.setOnAction(event -> ustawAktywny((Samochod) carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny((Samochod) carComboBox.getSelectionModel().getSelectedItem());
        mapPane.setOnMouseClicked(event -> {
            Pozycja cel = new Pozycja(event.getX(), event.getY());
            samochod.jedzDo(cel);
        });

    }

    private void refresh() {
        carView.setTranslateX(samochod.getPozycja().getX());
        carView.setTranslateY(samochod.getPozycja().getY());
        carModelTextField.setText(samochod.getModel());
        numberTextField.setText(samochod.getNumber());
        carWeightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getAktPredkosc()));

        engineNameTextField.setText(String.valueOf(samochod.getSilnik().getNazwa()));
        enginePriceTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        gearboxNameTextField.setText(String.valueOf(samochod.getSkrzynia().getNazwa()));
        gearboxPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        gearboxWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktBieg()));

        clutchNameTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getNazwa()));
        clutchPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getWaga()));
        clutchStateTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getStanSprzegla()));

        StanSamochoduTextField.setText(samochod.getSilnik().czyWlaczony());
    }

    private void clear() {
        carModelTextField.clear();
        numberTextField.clear();
        carWeightTextField.clear();
        speedTextField.clear();

        engineNameTextField.clear();
        enginePriceTextField.clear();
        engineWeightTextField.clear();
        rpmTextField.clear();

        gearboxNameTextField.clear();
        gearboxPriceTextField.clear();
        gearboxWeightTextField.clear();
        gearTextField.clear();

        clutchNameTextField.clear();
        clutchPriceTextField.clear();
        clutchWeightTextField.clear();
        clutchStateTextField.clear();
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }
}
