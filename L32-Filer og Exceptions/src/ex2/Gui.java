package ex2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Gui extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Nov. 17, ex. 3");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView lvwPersons = new ListView<>();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblPersons = new Label("Persons:");
        pane.add(lblPersons, 0, 0);
        pane.add(lvwPersons, 0, 1);
        lvwPersons.setPrefHeight(250);
        Button btnAddPerson = new Button("Add Person");
        pane.add(btnAddPerson, 0, 2);
        btnAddPerson.setOnAction(event -> addPersonAction());
    }

    private void addPersonAction() {
        AddPersonWindow addPersonWindow = new AddPersonWindow();
        addPersonWindow.showAndWait();
        Person person = addPersonWindow.getPerson();
        if(person != null){
            lvwPersons.getItems().add(person.toString());
        }
    }
}
