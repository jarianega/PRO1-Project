package januar2021.gui;

import januar2021.controller.Controller;
import januar2021.model.Deltagelse;
import januar2021.model.DeltagerStatus;
import januar2021.model.Fag;
import januar2021.model.Lektion;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Gui extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Fraværssystem");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Fag> lvwFag = new ListView<>();
    private final ListView<Lektion> lvwLektioner = new ListView<>();
    private final ListView<Deltagelse> lvwDeltagelser = new ListView<>();
    private final ToggleGroup group = new ToggleGroup();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(20);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblFag = new Label("Fag");
        pane.add(lblFag, 0, 0);
        pane.add(lvwFag, 0, 1);
        lvwFag.setPrefHeight(200);
        Controller.initStorage();
        lvwFag.getItems().setAll(Controller.getFag());
        ChangeListener<Fag> fagListener = (ov, o, n) -> this.fagSelectionChanged();
        lvwFag.getSelectionModel().selectedItemProperty().addListener(fagListener);

        Label lblLektion = new Label("Lektion");
        pane.add(lblLektion, 1, 0);
        pane.add(lvwLektioner, 1, 1);
        lvwLektioner.setPrefHeight(200);
        ChangeListener<Lektion> lektionListener = (ov, o, n) -> this.lektionerSelectionChanged();
        lvwLektioner.getSelectionModel().selectedItemProperty().addListener(lektionListener);

        Label lblDeltagelse = new Label("Deltagelse");
        pane.add(lblDeltagelse, 2, 0);
        pane.add(lvwDeltagelser, 2, 1);
        lvwDeltagelser.setPrefHeight(200);

        Label lblFraværsårsager = new Label("Fraværsårsager");
        pane.add(lblFraværsårsager, 3, 0);
        VBox box = new VBox();
        pane.add(box,3,1);
        box.setSpacing(10);

        String[] fraværsårsager = {"Tilstede", "Fravær", "Syg", "Afbud"};
        for(int i = 0; i < 4; i++){
            RadioButton rb = new RadioButton();
            rb.setText(fraværsårsager[i]);
            rb.setToggleGroup(group);
            rb.setUserData(DeltagerStatus.values()[i]);
            box.getChildren().add(rb);
        }

        Button btnFravær = new Button("Fravær");
        box.getChildren().add(btnFravær);
        btnFravær.setOnAction(event -> fraværAction());
    }

    private void fagSelectionChanged() {
        Fag selectedFag = lvwFag.getSelectionModel().getSelectedItem();
        ArrayList<Lektion> lektioner = Controller.getLektioner(selectedFag);
        lvwLektioner.getItems().setAll(lektioner);
    }

    private void lektionerSelectionChanged() {
        Lektion selectedLektion = lvwLektioner.getSelectionModel().getSelectedItem();
        ArrayList<Deltagelse> deltagelser = Controller.getDeltagelser(selectedLektion);
        lvwDeltagelser.getItems().setAll(deltagelser);
    }

    private void fraværAction() {
        Deltagelse selectedDeltagelse = lvwDeltagelser.getSelectionModel().getSelectedItem();
        RadioButton rb = (RadioButton) group.getSelectedToggle();
        DeltagerStatus status = (DeltagerStatus) rb.getUserData();
        selectedDeltagelse.setStatus(status);
        lektionerSelectionChanged();
    }
}
