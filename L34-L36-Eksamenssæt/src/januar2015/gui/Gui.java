package januar2015.gui;

import januar2015.controller.Controller;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import januar2015.model.Kamp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Gui extends Application {

    @Override
    public void start(Stage stage){
        stage.setTitle("Administration af spiller deltagelse");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Object> lvwKampe = new ListView<>();
    private final TextField txfSpillested = new TextField();
    private final TextField txfSpilledato = new TextField();
    private final TextField txfSpilletid = new TextField();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        VBox box = new VBox();
        pane.add(box,0, 0,1,5);

        Label lblKampe = new Label("Kampe");
        box.getChildren().add(lblKampe);
        box.getChildren().add(lvwKampe);
        box.setSpacing(10);
        lvwKampe.setPrefHeight(150);
        lvwKampe.getItems().setAll(initText());
        ChangeListener<Object> listener = (ov, o, n) -> this.selectionChanged();
        lvwKampe.getSelectionModel().selectedItemProperty().addListener(listener);

        Label lblSpillested = new Label("Spillested:");
        pane.add(lblSpillested, 1, 0);
        pane.add(txfSpillested, 2, 0);

        Label lblSpilledato = new Label("Spilledato:");
        pane.add(lblSpilledato, 1, 1);
        pane.add(txfSpilledato, 2,1);

        Label lblSpilletid = new Label("Spilletid:");
        pane.add(lblSpilletid, 1, 2);
        pane.add(txfSpilletid, 2, 2);

        HBox btnBox = new HBox();
        pane.add(btnBox, 2, 3);
        btnBox.setSpacing(20);

        Button btnOpret = new Button("Opret");
        btnBox.getChildren().add(btnOpret);
        btnOpret.setOnAction(event -> opretAction());

        Button btnOpdater = new Button("Opdater");
        btnBox.getChildren().add(btnOpdater);
        btnOpdater.setOnAction(event -> opdaterAction());

        Button btnLavFil = new Button("Lav fil");
        pane.add(btnLavFil, 2, 4);
        btnLavFil.setOnAction(event -> lavFilAction());
    }

    private void opretAction() {
        String sted = txfSpillested.getText();
        LocalDate dato = LocalDate.parse(txfSpilledato.getText());
        LocalTime tid = LocalTime.parse(txfSpilletid.getText());

        Controller.createKamp(sted,dato,tid);
        lvwKampe.getItems().setAll(Controller.getKampe());
    }

    private void opdaterAction() {
        Kamp selectedKamp = (Kamp) lvwKampe.getSelectionModel().getSelectedItem();
        String sted = txfSpillested.getText();
        LocalDate dato = LocalDate.parse(txfSpilledato.getText());
        LocalTime tid = LocalTime.parse(txfSpilletid.getText());

        Controller.updateKamp(selectedKamp, sted,dato,tid);
        lvwKampe.getItems().setAll(Controller.getKampe());
    }

    private void lavFilAction() {
        Kamp selectedKamp = (Kamp) lvwKampe.getSelectionModel().getSelectedItem();
        selectedKamp.spillerHonorar("Eksamenssæt/src/model/spillerHonorar.txt");
    }

    private void selectionChanged() {
        Kamp selectedKamp = (Kamp) lvwKampe.getSelectionModel().getSelectedItem();

        if(selectedKamp == null){
            return;
        }

        txfSpillested.setText(selectedKamp.getSted());
        txfSpilledato.setText(selectedKamp.getDato().toString());
        txfSpilletid.setText(selectedKamp.getTid().toString());
    }

    private ArrayList<Kamp> initText() {
        Controller.createSomeObjects();
        return Controller.getKampe();
    }
}
