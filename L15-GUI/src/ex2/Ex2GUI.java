package ex2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex2GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 2");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private TextField textField = new TextField();

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label number = new Label("Number:");
        pane.add(number,0,1);

        pane.add(textField,1,1);

        Button inc = new Button("Inc");
        pane.add(inc,2,0);
        inc.setOnAction(event -> this.incAction());
        Button dec = new Button("Dec");
        pane.add(dec,2,2);
        dec.setOnAction(event -> this.decAction());
    }

    private void incAction(){
        String input = textField.getText();
        int number = Integer.parseInt(input);
        String output = Integer.toString(number+1);
        textField.setText(output);
    }

    private void decAction(){
        String input = textField.getText();
        int number = Integer.parseInt(input);
        String output = Integer.toString(number-1);
        textField.setText(output);
    }
}
