package ex5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Ex5GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 5");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    TextField nameField = new TextField();
    TextArea textArea = new TextArea();
    ArrayList<String> nameList = new ArrayList<>();

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label name = new Label("Name:");
        pane.add(name,0,0);

        pane.add(nameField,0,1);
        pane.add(textArea, 0, 3);

        Button add = new Button("Add");
        pane.add(add,0,2);
        add.setOnAction(event -> addAction());
    }

    private void addAction(){
        String name = nameField.getText();
        nameList.add(name);
        textArea.setText(nameList.toString().join("\n",nameList));
    }
}
