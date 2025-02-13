package gui;

import controller.Controller;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.Medarbejder;
import model.Vagt;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Gui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Kantinens vagtplanlægning");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Medarbejder> lvwMedarbejdere = new ListView<>();
    private final ListView<Vagt> lvwVagter = new ListView<>();
    private final TextArea txaValgtVagt = new TextArea();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(20);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblMedarbejdere = new Label("Alle medarbejdere");
        pane.add(lblMedarbejdere, 0, 0);
        pane.add(lvwMedarbejdere, 0, 1);
        lvwMedarbejdere.setPrefHeight(300);
        Controller.initStorage();
        lvwMedarbejdere.getItems().setAll(Controller.getMedarbejdere());

        Label lblVagter = new Label("Alle vagter");
        pane.add(lblVagter, 1, 0);
        pane.add(lvwVagter, 1, 1);
        lvwVagter.setPrefHeight(300);
        lvwVagter.getItems().setAll(Controller.getVagter());
        ChangeListener<Vagt> vagtListener = (obs, o, n) -> this.vagtSelectionChanged();
        lvwVagter.getSelectionModel().selectedItemProperty().addListener(vagtListener);

        Label lblValgtVagt = new Label("Valgt vagt");
        pane.add(lblValgtVagt, 2, 0);
        pane.add(txaValgtVagt, 2, 1);
        txaValgtVagt.setPrefHeight(300);
        txaValgtVagt.setPrefWidth(300);

        Button btnTildelVagt = new Button("Tildel vagt");
        pane.add(btnTildelVagt, 1, 2);
        btnTildelVagt.setOnAction(event -> tildelVagtAction());
        Button btnUdskrivFil = new Button("Udskriv vagt til fil");
        pane.add(btnUdskrivFil, 2, 2);
        btnUdskrivFil.setOnAction(event -> udskrivFilOnAction());
    }

    private void vagtSelectionChanged() {
        Vagt selectedVagt = lvwVagter.getSelectionModel().getSelectedItem();
        StringBuilder text = new StringBuilder();
        text.append("Navn: " + selectedVagt.getNavn() + "\n");
        text.append("Fra: " + selectedVagt.getTidFra() + "\n");
        text.append("Til: " + selectedVagt.getTidTil() + "\n");
        text.append("Status: " + selectedVagt.status() + "\n");
        text.append("Tilknyttede medarbejdere:\n");
        for(Medarbejder medarbejder : selectedVagt.getMedarbejdere()){
            text.append(medarbejder.getNavn() + " ");
        }
        txaValgtVagt.setText(String.valueOf(text));
    }

    private void tildelVagtAction() {
        Medarbejder selectedMedarbejder = lvwMedarbejdere.getSelectionModel().getSelectedItem();
        Vagt selectedVagt = lvwVagter.getSelectionModel().getSelectedItem();
        try{
            Controller.addVagtToMedarbejder(selectedMedarbejder, selectedVagt);
            vagtSelectionChanged();
        }
        catch (RuntimeException exception){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Tildel vagt");
            alert.setHeaderText("Vagt kan ikke tildeles");
            alert.setContentText(String.valueOf(exception.getMessage()));
            alert.show();
        }
    }

    private void udskrivFilOnAction() {
        File file = new File("Semesterprøve/src/gui/Vagt.txt");

        try(PrintWriter writer = new PrintWriter(file)){
            writer.println(txaValgtVagt.getText());
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
