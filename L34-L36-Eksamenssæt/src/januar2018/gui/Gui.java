package januar2018.gui;

import januar2018.controller.Controller;
import januar2018.model.Arrangement;
import januar2018.model.Tutor;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Gui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Administration af tutorer og arrangementer");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    public final ListView<Tutor> lvwTutorer = new ListView<>();
    public final ListView<Arrangement> lvwTutorArrangementer = new ListView<>();
    public final ListView<Arrangement> lvwArrangementer = new ListView<>();
    public final TextField txfNavn = new TextField();
    public final TextField txfEmail = new TextField();
    Label lblException = new Label("Tutor deltager allerede i arrangement på dette tidspunkt");

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(20);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblTutorer = new Label("Tutorer");
        pane.add(lblTutorer,0,0);
        pane.add(lvwTutorer,0,1,1,3);
        lvwTutorer.setPrefHeight(250);
        lvwTutorer.getItems().setAll(Controller.getTutorer());
        ChangeListener<Tutor> tutorListener = (ov, o, n) -> this.tutorSelectionChanged();
        lvwTutorer.getSelectionModel().selectedItemProperty().addListener(tutorListener);

        Label lblNavn = new Label("Navn");
        pane.add(lblNavn,1,0);
        Label lblEmail = new Label("Email");
        pane.add(lblEmail,1,1);
        Label lblArrangementer = new Label("Arrangementer");
        pane.add(lblArrangementer,1,2);

        pane.add(txfNavn,2,0);
        pane.add(txfEmail,2,1);
        pane.add(lvwTutorArrangementer,2,2);
        lvwTutorArrangementer.setPrefHeight(50);
        Button btnFjern = new Button("Fjern");
        pane.add(btnFjern,2,3);
        btnFjern.setOnAction(event -> fjernAction());
        lblException.setTextFill(Color.RED);
        pane.add(lblException, 2, 4);
        lblException.setVisible(false);

        Label lblAlleMulige = new Label("Alle mulige arrangementer");
        pane.add(lblAlleMulige,3,1);
        pane.add(lvwArrangementer,3,2);
        lvwArrangementer.setPrefHeight(100);
        lvwArrangementer.getItems().setAll(Controller.getArrangementer());
        ChangeListener<Arrangement> arrangementListener = (ov, o, n) -> this.arrangementSelectionChanged();
        lvwArrangementer.getSelectionModel().selectedItemProperty().addListener(arrangementListener);
        Button btnTilføj = new Button("Tilføj");
        pane.add(btnTilføj,3,3);
        btnTilføj.setOnAction(event -> tilføjAction());
    }

    private void tutorSelectionChanged() {
        lblException.setVisible(false);
        Tutor selectedTutor = lvwTutorer.getSelectionModel().getSelectedItem();
        txfNavn.setText(selectedTutor.getNavn());
        txfEmail.setText(selectedTutor.getEmail());
        lvwTutorArrangementer.getItems().setAll(selectedTutor.getArrangementer());
    }

    private void fjernAction() {
        Tutor selectedTutor = lvwTutorer.getSelectionModel().getSelectedItem();
        Arrangement selectedArrangement = lvwTutorArrangementer.getSelectionModel().getSelectedItem();
        Controller.removeArrangementFromTutor(selectedTutor, selectedArrangement);
        lvwTutorArrangementer.getItems().setAll(selectedTutor.getArrangementer());
    }

    private void tilføjAction() {
        Tutor selectedTutor = lvwTutorer.getSelectionModel().getSelectedItem();
        Arrangement selectedArrangement = lvwArrangementer.getSelectionModel().getSelectedItem();
        try{
            Controller.addArrangementToTutor(selectedTutor, selectedArrangement);
        }
        catch (RuntimeException exception){
            lblException.setVisible(true);
        }
        lvwTutorArrangementer.getItems().setAll(selectedTutor.getArrangementer());
    }

    private void arrangementSelectionChanged() {
        lblException.setVisible(false);
    }
}
