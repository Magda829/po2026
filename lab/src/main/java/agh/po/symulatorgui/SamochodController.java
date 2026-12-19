package agh.po.symulatorgui;
import agh.po.symulator.Samochod;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SamochodController {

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
    private int obroty_zmiana = 100;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;
    private SkrzyniaBiegow skrzynia;
    private Sprzeglo sprzeglo;

    public void onStartButton() {
        samochod.wlacz();
        System.out.println("Samochod wlaczony");
        refresh();
    }

    public void onStopButton() {
        samochod.wylacz();
        System.out.println("Samochod wylaczony");
        refresh();
    }
    public void onGasDownButton() {
        try {
            samochod.getSilnik().zmniejszObroty(obroty_zmiana);
            refresh();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onGasUpButton() {
        try {
            samochod.getSilnik().zwiekszObroty(obroty_zmiana);
            refresh();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onAddNewButton() {
        System.out.println("Dodaj nowy samochod");
        refresh();
    }

    public void onRemoveButton() {
        try {
            samochody.remove(samochod);
            carComboBox.getSelectionModel().selectNext();
            refresh();
        } catch (Exception e) {
            clear();
        }
    }

    public void onGearUpButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
            refresh();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onGearDownButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
            refresh();
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    public void onClutchUpButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    public void onClutchDownButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    public void onButton() {}

    public void onCarComboBox() {
        carComboBox.setOnAction(event -> {
            samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
            refresh();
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
            samochody.add(new Samochod("Fiat", "KR 12345", 5));
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
        try {
            samochody.add(new Samochod("Audi", "KR 67890", 6));
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
        try {
            samochody.add(new Samochod("BMW", "TJE 676767", 6));
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
        try {
            samochody.add(new Samochod("Ford", "TK 78942", 6));
        } catch(Exception e) {
            pokazBlad(e.getMessage());
        }
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = (Samochod) carComboBox.getSelectionModel().getSelectedItem();
        refresh();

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

}
