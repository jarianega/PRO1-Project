package opg3.gui;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import opg3.controller.Controller;
import opg3.model.Newsflash;
import opg3.storage.Storage;

import java.util.Optional;

public class GUI extends Application {
    public void start(Stage stage){
        stage.setTitle("Newsflashes");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Newsflash> lvwHeaders = new ListView<>();
    private final TextArea txaContent = new TextArea();

    private void initContent(GridPane pane) {
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setGridLinesVisible(false);

        Label lblTitle = new Label("The Academy Xpress");
        pane.add(lblTitle, 0, 0,2,1);
        Font font = new Font(40);
        lblTitle.setFont(font);

        Label lblHeaders = new Label("Headers");
        pane.add(lblHeaders, 0, 1);

        Label lblContent = new Label("Content");
        pane.add(lblContent, 1, 1);

        pane.add(lvwHeaders, 0, 2);
        lvwHeaders.setEditable(false);
        lvwHeaders.getItems().setAll(Storage.getNewsflashes());

        ChangeListener<Newsflash> listener = (ov, o, n) -> this.selectedHeaderChanged();
        lvwHeaders.getSelectionModel().selectedItemProperty().addListener(listener);

        pane.add(txaContent, 1, 2);
        txaContent.setEditable(false);

        HBox box = new HBox();
        pane.add(box, 0, 3,2,1);
        box.setPadding(new Insets(10));
        box.setAlignment(Pos.BASELINE_CENTER);
        box.setSpacing(70);

        Button btnAdd = new Button("Add");
        box.getChildren().add(btnAdd);
        btnAdd.setOnAction(event -> addAction());

        Button btnDelete = new Button("Delete");
        box.getChildren().add(btnDelete);
        btnDelete.setOnAction(event -> deleteAction());

        Button btnUpdate = new Button("Update");
        box.getChildren().add(btnUpdate);
        btnUpdate.setOnAction(event -> updateAction());
    }

    private void selectedHeaderChanged() {
        Newsflash newsflash = lvwHeaders.getSelectionModel().getSelectedItem();
        txaContent.setText(newsflash.getContent());
    }

    private void addAction() {
        Window dialog = new Window("Add Newsflash", null);
        dialog.showAndWait();

        // Wait for the modal dialog to close

        lvwHeaders.getItems().setAll(Storage.getNewsflashes());
        int index = lvwHeaders.getItems().size() - 1;
        lvwHeaders.getSelectionModel().select(index);
    }

    private void deleteAction() {
        Newsflash newsflash = lvwHeaders.getSelectionModel().getSelectedItem();
        if(newsflash == null){
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Newsflash");
        alert.setHeaderText("Are you sure?");
        Optional<ButtonType> result = alert.showAndWait();

        // wait for the modal dialog to close

        if (result.isPresent() && (result.get() == ButtonType.OK)) {
            Controller.deleteNewsflash(newsflash);
            lvwHeaders.getItems().setAll(Storage.getNewsflashes());
            this.selectedHeaderChanged();
        }

        // wait for the modal dialog to close
    }

    private void updateAction() {
        Newsflash newsflash = lvwHeaders.getSelectionModel().getSelectedItem();
        if(newsflash == null){
            return;
        }

        Window dialog = new Window("Update Newsflash", newsflash);
        dialog.showAndWait();

        // Wait for the modal dialog to close

        int selectIndex = lvwHeaders.getSelectionModel().getSelectedIndex();
        lvwHeaders.getItems().setAll(Storage.getNewsflashes());
        lvwHeaders.getSelectionModel().select(selectIndex);
    }
}
