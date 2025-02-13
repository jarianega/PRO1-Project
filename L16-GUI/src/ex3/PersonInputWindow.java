package ex3;

import ex1.Person;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class PersonInputWindow extends Stage {

    public PersonInputWindow(String title, Stage owner) {
        this.initOwner(owner);
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(200);
        this.setResizable(false);

        this.setTitle(title);
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private final TextField txfName = new TextField();
    private final TextField txfTitle = new TextField();
    private final CheckBox cbSenior = new CheckBox("Senior");
    private Person newPerson = null;

    private void initContent(GridPane pane){
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblName = new Label("Name:");
        pane.add(lblName, 0, 0);
        Label lblTitle = new Label("Title:");
        pane.add(lblTitle, 0, 1);

        pane.add(cbSenior, 1, 2);

        pane.add(txfName, 1, 0,2,1);
        pane.add(txfTitle, 1, 1,2,1);

        Button ok = new Button("OK");
        pane.add(ok, 2, 3);
        ok.setOnAction(event -> okAction());
        Button cancel = new Button("Cancel");
        pane.add(cancel, 1, 3);
        cancel.setOnAction(event -> cancelAction());
    }

    public Person getPerson(){
        return newPerson;
    }

    private void okAction(){
        String name = txfName.getText();
        String title = txfTitle.getText();
        newPerson = new Person(name,title,cbSenior.isSelected());
        PersonInputWindow.this.hide();
        txfName.clear();
        txfTitle.clear();
    }

    private void cancelAction(){
        newPerson = null;
        PersonInputWindow.this.hide();
        txfName.clear();
        txfTitle.clear();
    }
}
