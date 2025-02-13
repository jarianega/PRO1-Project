package ex4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Ex4GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Boys");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final TextField txfName = new TextField();
    private final ListView<String> lvwNames = new ListView<>();
    private final ArrayList<String> names = new ArrayList<>();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblNames = new Label("Names:");
        pane.add(lblNames, 0, 0);
        Label lblName = new Label("Name:");
        pane.add(lblName, 0, 1);
        pane.add(lvwNames, 1, 0);
        lvwNames.setPrefHeight(200);
        lvwNames.setPrefWidth(200);
        pane.add(txfName, 1, 1);
        Button btnAdd = new Button("Add");
        pane.add(btnAdd, 2, 1);
        btnAdd.setOnAction(event -> this.btnAddAction());
    }

    private void btnAddAction(){
        String name = txfName.getText();
        names.add(name);
        lvwNames.getItems().setAll(names);
    }
}
