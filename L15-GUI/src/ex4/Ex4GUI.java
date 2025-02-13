package ex4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex4GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 4");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private TextField input = new TextField();
    private TextField output = new TextField();
    private CheckBox celcius = new CheckBox("Celcius");
    private CheckBox fahrenheit = new CheckBox("Fahrenheit");

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        pane.add(input,0,0,2,1);
        output.setEditable(false);
        pane.add(output,3,0);

        Button convert = new Button("Convert ->");
        pane.add(convert, 2, 0);
        convert.setOnAction(event -> this.convertAction());

        pane.add(celcius,0,1);
        celcius.setOnAction(event -> this.celciusAction());
        pane.add(fahrenheit, 1, 1);
        fahrenheit.setOnAction(event -> this.fahrenheitAction());
    }

    private void celciusAction(){
        fahrenheit.setSelected(false);
    }

    private void fahrenheitAction(){
        celcius.setSelected(false);
    }

    private void convertAction(){
        double degrees = Double.parseDouble(input.getText());
        if(celcius.isSelected()){
            String output = Double.toString(5/9 * (degrees - 32));
            this.output.setText(output);
        }
        if(fahrenheit.isSelected()){
            String output = Double.toString(9/5 * degrees + 32);
            this.output.setText(output);
        }
    }
}
