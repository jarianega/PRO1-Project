package ex1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Ex1GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Person administration");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final TextField txfName = new TextField();
    private final TextField txfTitle = new TextField();
    private final ListView<ex1.Person> lvwPersons = new ListView<>();
    private final ArrayList<ex1.Person> persons = new ArrayList<>();
    CheckBox cbSenior = new CheckBox("Senior");

    private void initContent(GridPane pane){
        this.initPersons();
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblName = new Label("Name:");
        pane.add(lblName, 0, 0);
        Label lblTitle = new Label("Title:");
        pane.add(lblTitle, 0, 1);
        Label lblPersons = new Label("Persons:");
        pane.add(lblPersons, 0, 3);

        pane.add(cbSenior, 1, 2);

        Button btnAddPerson = new Button("Add person");
        pane.add(btnAddPerson, 2, 2);
        btnAddPerson.setOnAction(event -> this.btnAddPerson());

        pane.add(txfName, 1, 0);
        pane.add(txfTitle, 1, 1);
        pane.add(lvwPersons, 1, 3);
        lvwPersons.setPrefWidth(200);
        lvwPersons.setPrefHeight(200);
        lvwPersons.getItems().setAll(persons);
    }

    private void btnAddPerson(){
        String name = txfName.getText();
        String title = txfTitle.getText();
        if(name.length() > 0 && title.length() > 0){
            ex1.Person newPerson = new ex1.Person(name,title,cbSenior.isSelected());
            persons.add(newPerson);
            lvwPersons.getItems().setAll(persons);
        }
        else{
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Add person");
            alert.setHeaderText("Information missing");
            alert.setContentText("Type the name or title of the person");
            alert.show();
        }
    }

    private void initPersons(){
        persons.add(new ex1.Person("Jan Petersen", "Doktor", true));
        persons.add(new ex1.Person("Hans Madsen", "Underviser", false));
        persons.add(new ex1.Person("Pia Madsen", "Mekaniker", true));
        persons.add(new ex1.Person("Søren Sørensen", "Landmand", false));
        persons.add(new ex1.Person("Birgitte Jensen", "Politimand", false));
    }
}
