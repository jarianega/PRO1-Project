package ex3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex3GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 3");
        GridPane pane = new GridPane();
        this.initContent(pane);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private TextField investmentField = new TextField();
    private TextField yearsField = new TextField();
    private TextField interestField = new TextField();
    private TextField futureValueField = new TextField();

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label investment = new Label("Investment:");
        pane.add(investment,0,0);
        Label years = new Label("Years");
        pane.add(years,0,1);
        Label interest = new Label("Interest (%):");
        pane.add(interest,0,2);
        Label futureValue = new Label("Future value:");
        pane.add(futureValue, 0, 4);

        pane.add(investmentField,1,0);
        pane.add(yearsField,1,1);
        pane.add(interestField,1,2);
        pane.add(futureValueField,1,4);

        Button calculate = new Button("Calculate");
        pane.add(calculate,1,3);
        calculate.setOnAction(event -> this.calculateAction());
    }

    private void calculateAction(){
        String investmentString = investmentField.getText();
        double investmentDouble = Double.parseDouble(investmentString);
        String yearsString = yearsField.getText();
        double yearsDouble = Double.parseDouble(yearsString);
        String interestString = interestField.getText();
        double interestDouble = Double.parseDouble(interestString);
        double futureValueDouble = investmentDouble * Math.pow(1 + (interestDouble / 100), yearsDouble);
        String futureValueString = Double.toString(futureValueDouble);
        futureValueField.setText(futureValueString);
    }
}
