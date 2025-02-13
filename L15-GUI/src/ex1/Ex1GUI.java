package ex1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex1GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 1");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    TextField firstNameTextField = new TextField();
    TextField lastNameTextField = new TextField();
    TextField fullNameTextField = new TextField();

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label firstName = new Label("First name:");
        pane.add(firstName,0,0);
        Label lastName = new Label("Last name:");
        pane.add(lastName,1,0);
        Label fullName = new Label("Full name:");
        pane.add(fullName,0,2);

        pane.add(firstNameTextField,0,1);
        pane.add(lastNameTextField, 1, 1);
        fullNameTextField.setEditable(false);
        pane.add(fullNameTextField,0,3, 2,1);

        Button combine = new Button("Combine");
        pane.add(combine,1,4);
        combine.setOnAction(event -> this.combineAction());
    }

    private void combineAction(){
        String firstName = firstNameTextField.getText().trim();
        String lastName = lastNameTextField.getText().trim();
        fullNameTextField.setText(firstName + " " + lastName);
    }
}
