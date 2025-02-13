package januar2017.gui;

import januar2017.controller.Controller;
import januar2017.model.Område;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class OpretPladsWindow extends Stage{
    public OpretPladsWindow(String title, Stage owner){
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

    private final TextField txfNummer = new TextField();
    private final CheckBox cbSpillekonsol = new CheckBox("Med spillekonsol");
    private final TextField txfKonsolType = new TextField();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblNummer = new Label("Nummer:");
        pane.add(lblNummer, 0, 0);
        pane.add(txfNummer, 1, 0,2,1);

        pane.add(cbSpillekonsol, 1, 1,2,1);
        cbSpillekonsol.setOnAction(event -> spilleKonsolAction());

        Label lblKonsolType = new Label("Konsol type:");
        pane.add(lblKonsolType, 1, 2);
        pane.add(txfKonsolType, 2, 2);
        txfKonsolType.setDisable(true);

        HBox box = new HBox();
        box.setSpacing(20);
        pane.add(box, 1, 3,2,1);

        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(event -> cancelAction());
        box.getChildren().add(btnCancel);

        Button btnOK = new Button("OK");
        btnOK.setOnAction(event -> okAction());
        box.getChildren().add(btnOK);
    }

    private void spilleKonsolAction() {
        txfKonsolType.setDisable(false);
    }

    private void cancelAction() {
        close();
    }

    private void okAction() {
        int nummer = Integer.parseInt(txfNummer.getText());
        if(cbSpillekonsol.isSelected()){
            String konsolType = txfKonsolType.getText();
            Controller.createKonsolPlads(nummer,Område.STANDARD,konsolType);
        } else{
            Controller.createPlads(nummer, Område.STANDARD);
        }
        close();
    }
}
