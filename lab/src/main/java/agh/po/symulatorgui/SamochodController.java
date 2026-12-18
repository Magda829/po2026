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

    private int obroty_zmiana = 500;
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    //private Samochod samochod2 = new Samochod("Fiat", "KR 12345", 6);

    public void onStart()
    {}

}
