package januar2017.gui;

import januar2017.controller.Controller;
import januar2017.model.Område;
import januar2017.model.Plads;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Gui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Netcafé administration");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();

        opretPladsWindow = new OpretPladsWindow("Opret standard plads", stage);
    }

    private OpretPladsWindow opretPladsWindow;
    private final ListView<Plads> lvwPladser = new ListView<>();
    private final ToggleGroup toggleGroup = new ToggleGroup();
    private final TextField txfNummer = new TextField();
    private final TextField txfFundetPlads = new TextField();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblPladser = new Label("Pladser:");
        pane.add(lblPladser, 0, 0);
        pane.add(lvwPladser, 0, 1,2,1);
        lvwPladser.setPrefHeight(250);
        Controller.initStorage();
        lvwPladser.getItems().setAll(Controller.getPladser());

        Button btnOpretStandardPlads = new Button("Opret standard plads");
        pane.add(btnOpretStandardPlads, 2, 1);
        btnOpretStandardPlads.setOnAction(event -> opretStandardPladsAction());

        Label lblOmråde = new Label("Område:");
        pane.add(lblOmråde, 0, 2);

        VBox box = new VBox();
        pane.add(box, 1, 2);

        String[] områdeStrings = { "STANDARD", "VIP", "BØRNE", "TURNERING" };
        Område[] områder = { Område.STANDARD, Område.VIP, Område.BØRNE, Område.TURNERING };

        for (int i = 0; i < områder.length; i++) {
            RadioButton rb = new RadioButton();
            box.getChildren().add(rb);
            rb.setText(områdeStrings[i]);
            rb.setUserData(områder[i]);
            rb.setToggleGroup(toggleGroup);
        }

        Label lblNummer = new Label("Nummer:");
        pane.add(lblNummer, 0, 3);
        pane.add(txfNummer, 1, 3);

        Button btnFindPlads = new Button("Find plads");
        pane.add(btnFindPlads, 2, 3);
        btnFindPlads.setOnAction(event -> findPladsAction());

        Label lblFundetPlads = new Label("Fundet plads:");
        pane.add(lblFundetPlads, 0, 4);
        pane.add(txfFundetPlads, 1, 4);
        txfFundetPlads.setDisable(true);
        txfFundetPlads.setEditable(false);
    }

    private void opretStandardPladsAction() {
        opretPladsWindow.showAndWait();
        lvwPladser.getItems().setAll(Controller.getPladser());
    }

    private void findPladsAction() {
        Område område = (Område) toggleGroup.getSelectedToggle().getUserData();
        int nummer = Integer.parseInt(txfNummer.getText());
        Plads plads = Controller.findPlads(område, nummer);
        txfFundetPlads.setText(plads.toString());
        txfFundetPlads.setDisable(false);
    }
}
