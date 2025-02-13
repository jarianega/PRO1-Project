package ex6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Ex6GUI extends Application {
    public void start(Stage stage) {
        stage.setTitle("Exercise 6");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    TextArea output = new TextArea();
    TextField inputName = new TextField();
    TextField inputAge = new TextField();
    CheckBox inputActive = new CheckBox();
    Button inc = new Button("Inc");
    Button reset = new Button("Reset");
    Button create = new Button("Create");
    Button update = new Button("Update");
    Button delete = new Button("Delete");
    Ex6Student student = null;

    private void initContent(GridPane pane){
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label studentInfo = new Label("Student info:");
        pane.add(studentInfo, 0, 0);
        Label name = new Label("Name:");
        pane.add(name, 0, 2);
        Label age = new Label("Age:");
        pane.add(age,0,3);
        Label active = new Label("Active:");
        pane.add(active, 0, 4);

        output.setEditable(false);
        pane.add(output, 0, 1,4,1);
        pane.add(inputName, 1, 2,3,1);
        inputName.focusedProperty().addListener(event -> this.inputNameAction());
        pane.add(inputAge, 1, 3,2,1);
        inputAge.focusedProperty().addListener(event -> this.inputAgeAction());
        pane.add(inputActive, 1, 4);
        inputActive.focusedProperty().addListener(event -> this.inputActiveAction());

        inc.setDisable(true);
        pane.add(inc,3, 3);
        inc.setOnAction(event -> this.incAction());
        reset.setDisable(true);
        pane.add(reset, 4, 3);
        reset.setOnAction(event -> this.resetAction());
        pane.add(create, 1, 5);
        create.setOnAction(event -> this.createAction());
        update.setDisable(true);
        pane.add(update, 2, 5);
        update.setOnAction(event -> this.updateAction());
        delete.setDisable(true);
        pane.add(delete, 3, 5);
        delete.setOnAction(event -> this.deleteAction());
    }

    private void inputNameAction(){
        if(student != null && inputName.focusedProperty().get()){
            update.setDisable(false);
        }
    }
    private void inputAgeAction(){
        if(student != null && inputAge.focusedProperty().get()){
            update.setDisable(false);
        }
        if(inputAge.focusedProperty().get()){
            inc.setDisable(false);
        }
        if(!inputAge.focusedProperty().get()){
            inc.setDisable(true);
        }
    }
    private void inputActiveAction(){
        if(student != null && inputActive.focusedProperty().get()){
            update.setDisable(false);
        }
    }

    private void incAction(){
        int age = Integer.parseInt(inputAge.getText());
        inputAge.setText(Integer.toString(age +1));
    }

    private void resetAction(){
        inputName.setText(student.getName());
        inputAge.setText(Integer.toString(student.getAge()));
        inputActive.setSelected(student.getActiveBoolean());
        reset.setDisable(true);
    }

    private void createAction(){
        student = new Ex6Student();
        student.setName(inputName.getText());
        student.setAge(Integer.parseInt(inputAge.getText()));
        student.setActive(inputActive.isSelected());
        output.setText("Name: " + student.getName() + "\n" + "Age: " + student.getAge() + "\n" + "Active: " + student.getActiveString());
        inputName.clear();
        inputAge.clear();
        inputActive.setSelected(false);
        reset.setDisable(false);
        delete.setDisable(false);
        create.setDisable(true);
    }

    //skal være afhængig af, at én af inputterne er 'aktive'
    private void updateAction(){
        if(!inputName.getText().isEmpty()){
            student.setName(inputName.getText());
        }
        if(!inputAge.getText().isEmpty()){
            student.setAge(Integer.parseInt(inputAge.getText()));
        }
        student.setActive(inputActive.isSelected());
        output.setText("Name: " + student.getName() + "\n" + "Age: " + student.getAge() + "\n" + "Active: " + student.getActiveString());
        inputName.clear();
        inputAge.clear();
        inputActive.setSelected(false);
    }

    private void deleteAction(){
        student = null;
        output.clear();
        inputName.clear();
        inputAge.clear();
        inputActive.setSelected(false);
        delete.setDisable(true);
        reset.setDisable(true);
        create.setDisable(false);
    }
}
