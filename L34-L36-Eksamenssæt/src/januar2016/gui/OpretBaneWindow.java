package januar2016.gui;

import januar2016.controller.Controller;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class OpretBaneWindow extends Stage {
    public OpretBaneWindow(String title, Stage owner){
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
    private final TextField txfInfo = new TextField();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblNummer = new Label("Nummer:");
        pane.add(lblNummer, 0, 0);
        pane.add(txfNummer, 1, 0);
        
        Label lblInfo = new Label("Info");
        pane.add(lblInfo, 0, 1);
        pane.add(txfInfo, 1, 1);

        HBox box = new HBox();
        box.setSpacing(20);
        pane.add(box,0,2);
        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(event -> cancelAction());
        box.getChildren().add(btnCancel);
        Button btnOK = new Button("OK");
        btnOK.setOnAction(event -> okAction());
        box.getChildren().add(btnOK);
    }

    private void cancelAction() {
        close();
    }

    private void okAction() {
        int nummer = Integer.parseInt(txfNummer.getText());
        String info = txfInfo.getText();
        Controller.createBane(nummer,info);
        close();
    }
}
