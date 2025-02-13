package opg3.gui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import opg3.controller.Controller;
import opg3.model.Newsflash;

public class Window extends Stage {
    private Newsflash newsflash;

    public Window(String title, Newsflash newsflash) {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);

        this.newsflash = newsflash;
        this.setTitle(title);

        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);
    }

    private final TextField txfHeader = new TextField();
    private final TextArea txaContent = new TextArea();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblHeader = new Label("Header:");
        pane.add(lblHeader, 0, 0,2,1);

        pane.add(txfHeader,0,1,2,1);

        Label lblContent = new Label("Content:");
        pane.add(lblContent, 0, 2,2,1);

        pane.add(txaContent, 0, 3,2,1);

        Button btnOK = new Button("OK");
        pane.add(btnOK, 0, 4);
        btnOK.setOnAction(event -> okAction());

        Button btnCancel = new Button("Cancel");
        pane.add(btnCancel, 1, 4);
        btnCancel.setOnAction(event -> cancelAction());

        if(newsflash != null){
            txfHeader.setText(newsflash.getHeader());
            txaContent.setText(newsflash.getContent());
        }
    }

    private void okAction() {
        String header = txfHeader.getText();
        String content = txaContent.getText();

        if(newsflash != null){
            Controller.updateNewsflash(newsflash, header, content);
        }
        else{
            Controller.createNewsflash(header, content);
        }

        this.hide();
    }

    private void cancelAction() {
        this.hide();
    }
}
