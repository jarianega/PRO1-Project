package ex5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Ex5GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Boys and girls");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final TextField txfName = new TextField();
    private final ListView<String> lvwNames = new ListView<>();
    private final ArrayList<String> boyNames = new ArrayList<>();
    private final ArrayList<String> girlNames = new ArrayList<>();
    private final ToggleGroup group = new ToggleGroup();
    private final RadioButton rbBoy = new RadioButton();
    private final RadioButton rbGirl = new RadioButton();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        HBox box = new HBox();
        pane.add(box, 1, 0);
        rbBoy.setPrefWidth(70);
        rbBoy.setText("Boy");
        rbGirl.setText("Girl");
        rbBoy.setToggleGroup(group);
        rbGirl.setToggleGroup(group);
        box.getChildren().add(rbBoy);
        box.getChildren().add(rbGirl);
        rbBoy.setOnAction(event -> this.boyAction());
        rbGirl.setOnAction(event -> this.girlAction());

        Label lblNames = new Label("Names:");
        pane.add(lblNames, 0, 1);
        Label lblName = new Label("Name:");
        pane.add(lblName, 0, 2);
        pane.add(lvwNames, 1, 1);
        lvwNames.setPrefHeight(200);
        lvwNames.setPrefWidth(200);
        pane.add(txfName, 1, 2);
        Button btnAdd = new Button("Add");
        pane.add(btnAdd, 2, 2);
        btnAdd.setOnAction(event -> this.btnAddAction());
    }

    private void boyAction(){
        lvwNames.getItems().setAll(boyNames);
    }

    private void girlAction(){
        lvwNames.getItems().setAll(girlNames);
    }

    private void btnAddAction(){
        String name = txfName.getText().trim();
        RadioButton rb = (RadioButton) group.getSelectedToggle();
        if(rbBoy.isSelected()){
            boyNames.add(name);
            boyAction();
        }
        else if(rbGirl.isSelected()){
            girlNames.add(name);
            girlAction();
        }
        txfName.clear();
    }
}
