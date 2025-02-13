package ex2.gui;

import ex2.controller.Controller;
import ex2.model.Område;
import ex2.storage.Storage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Gui extends Application {
    public void start(Stage stage){
        stage.setTitle("Netcafe administration");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<String> lvwpladser = new ListView<>();
    private final RadioButton rbStandard = new RadioButton("Standard");
    private final RadioButton rbVIP = new RadioButton("VIP");
    private final RadioButton rbBørne = new RadioButton("Børne");
    private final RadioButton rbTurnering = new RadioButton("Turnering");
    ToggleGroup toggleGroup = new ToggleGroup();
    private final TextField txfNummer = new TextField();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setVgap(20);
        pane.setHgap(20);

        Label lblPladser = new Label("Pladser:");
        pane.add(lblPladser, 0, 0);

        pane.add(lvwpladser, 0, 1,3,1);
        lvwpladser.setPrefHeight(200);
        Controller.initStorage();
        for(int i = 0; i < Storage.getPladser().size(); i++){
            lvwpladser.getItems().addAll("Plads " + Storage.getPladser().get(i).getNr() + ", "
                    + Storage.getPladser().get(i).getOmråde());
        }

        Label lblOmråde = new Label("Område:");
        pane.add(lblOmråde, 0, 2);

        VBox box = new VBox();
        pane.add(box,2,2);
        box.getChildren().add(rbStandard);
        box.getChildren().add(rbVIP);
        box.getChildren().add(rbBørne);
        box.getChildren().add(rbTurnering);
        rbStandard.setToggleGroup(toggleGroup);
        rbVIP.setToggleGroup(toggleGroup);
        rbBørne.setToggleGroup(toggleGroup);
        rbTurnering.setToggleGroup(toggleGroup);

        Label lblNummer = new Label("Nummer:");
        pane.add(lblNummer, 0, 3);

        pane.add(txfNummer, 1, 3,2,1);

        Button btnOpret = new Button("Opret");
        pane.add(btnOpret, 1, 4);
        btnOpret.setOnAction(event -> opretAction());
    }

    private void opretAction() {
        int nr = Integer.parseInt(txfNummer.getText());
        Område område = null;
        if(rbStandard.isSelected()){
            område = Område.STANDARD;
        }
        if(rbVIP.isSelected()){
            område = Område.VIP;
        }
        if(rbBørne.isSelected()){
            område = Område.BØRNE;
        }
        if(rbTurnering.isSelected()){
            område = Område.TURNERING;
        }
        Controller.createPlads(nr, område);
        // kunne i stedet være Controller.createPlads(nr, toggleGroup.getSelected.getText.toUpperCase ...)

        lvwpladser.getItems().clear();
        for(int i = 0; i < Storage.getPladser().size(); i++){
            lvwpladser.getItems().addAll("Plads " + Storage.getPladser().get(i).getNr() + ", "
                    + Storage.getPladser().get(i).getOmråde());
        }
    }
}
