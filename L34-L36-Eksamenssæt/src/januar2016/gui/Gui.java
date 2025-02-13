package januar2016.gui;

import januar2016.controller.Controller;
import januar2016.model.Bane;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalTime;


public class Gui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Booking af tennisbaner");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();

        opretBaneWindow = new OpretBaneWindow("Opret bane", stage);
    }

    private OpretBaneWindow opretBaneWindow;
    private final TextField txfDato = new TextField();
    private final ListView<Bane> lvwBaner = new ListView<>();
    private final ListView<LocalTime> lvwLedigeTider = new ListView<>();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);
        
        Label lblDato = new Label("Dato:");
        pane.add(lblDato, 0, 0);
        pane.add(txfDato, 0, 1);
        
        Label lblBaner = new Label("Baner:");
        pane.add(lblBaner, 0, 2);
        pane.add(lvwBaner, 0, 3);
        Controller.initStorage();
        lvwBaner.getItems().setAll(Controller.getBaner());
        ChangeListener<Bane> listener = (ov, o, n) -> this.selectionChanged();
        lvwBaner.getSelectionModel().selectedItemProperty().addListener(listener);

        Button btnOpretBane = new Button("Opret bane");
        pane.add(btnOpretBane, 0, 4);
        btnOpretBane.setOnAction(event -> opretBaneAction());
        
        Label lblLedigeTider = new Label("Ledige tider:");
        pane.add(lblLedigeTider, 1, 0);
        pane.add(lvwLedigeTider, 1, 1,1,3);
    }

    private void selectionChanged() {
        Bane selected = lvwBaner.getSelectionModel().getSelectedItem();
        LocalDate dato = LocalDate.parse(txfDato.getText());
        lvwLedigeTider.getItems().setAll(Controller.getLedigeTiderPaaDag(selected, dato));
    }

    private void opretBaneAction() {
        opretBaneWindow.showAndWait();
        lvwBaner.getItems().setAll(Controller.getBaner());
    }
}
