package januar2020.gui;

import januar2020.controller.Controller;
import januar2020.model.Festival;
import januar2020.model.Frivillig;
import januar2020.model.Job;
import januar2020.model.Vagt;
import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Gui extends Application {
    @Override
    public void start(Stage stage){
        stage.setTitle("Festival administration af frivillige");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }

    private final ListView<Object> lvwFestivaller = new ListView<>();
    private final ListView<Object> lvwJobs = new ListView<>();
    private final ListView<Object> lvwFrivillige = new ListView<>();
    private final TextArea txaTildelteJobs = new TextArea();
    private final TextField txfTimer = new TextField();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblFestivaller = new Label("Festivaller");
        pane.add(lblFestivaller, 0, 0);
        pane.add(lvwFestivaller, 0, 1);
        lvwFestivaller.prefHeight(20);
        lvwFestivaller.getItems().setAll(initTextFestivaller());
        ChangeListener<Object> listenerFestivaller = (ov, o, n) -> this.selectionChangedFestivaller();
        lvwFestivaller.getSelectionModel().selectedItemProperty().addListener(listenerFestivaller);

        Label lblJobs = new Label("Jobs");
        pane.add(lblJobs, 1, 0);
        pane.add(lvwJobs, 1, 1);
        lvwJobs.prefHeight(20);
        ChangeListener<Object> listenerJobs = (ov, o, n) -> this.selectionChangedJobs();
        lvwJobs.getSelectionModel().selectedItemProperty().addListener(listenerJobs);

        Label lblFrivillge = new Label("Frivillige");
        pane.add(lblFrivillge, 2, 0);
        pane.add(lvwFrivillige, 2, 1);
        lvwFrivillige.prefHeight(20);
        lvwFrivillige.getItems().setAll(initTextFrivillige());
        ChangeListener<Object> listenerFrivillige = (ov, o, n) -> this.selectionChangedFrivillige();
        lvwFrivillige.getSelectionModel().selectedItemProperty().addListener(listenerFrivillige);

        Label lblTildelteJobs = new Label("Tildelte jobs");
        pane.add(lblTildelteJobs, 3, 0);
        pane.add(txaTildelteJobs, 3, 1);
        txaTildelteJobs.prefHeight(20);
        txaTildelteJobs.setEditable(false);

        HBox box = new HBox();
        pane.add(box, 2, 2,2,1);
        box.setSpacing(20);
        Label lblTimer = new Label("Timer");
        box.getChildren().add(lblTimer);
        box.getChildren().add(txfTimer);
        Button btnTagVagt = new Button("Tag vagt");
        box.getChildren().add(btnTagVagt);
        btnTagVagt.setOnAction(event -> tagVagtAction());
    }

    private ArrayList<Festival> initTextFestivaller() {
        Controller.initStorage();
        return Controller.getFestivaller();
    }

    private void selectionChangedFestivaller() {
        Festival selectedFestival = (Festival) lvwFestivaller.getSelectionModel().getSelectedItem();
        lvwJobs.getItems().setAll(selectedFestival.getJobs());
    }

    private void selectionChangedJobs() {
        Job selectedJob = (Job) lvwJobs.getSelectionModel().getSelectedItem();
        for(Vagt vagt : selectedJob.getVagter()){
            lvwFrivillige.getItems().setAll(vagt.getFrivillig());
        }
    }

    private ArrayList<Frivillig> initTextFrivillige() {
        Controller.initStorage();
        return Controller.getFrivillige();
    }

    private void selectionChangedFrivillige() {
        txaTildelteJobs.clear();
        Frivillig selectedFrivillig = (Frivillig) lvwFrivillige.getSelectionModel().getSelectedItem();
        txaTildelteJobs.appendText(selectedFrivillig.getNavn() + "\n");
        txaTildelteJobs.appendText("Maks timer der ønskes er " + selectedFrivillig.getMaksAntalTimer() + "\n");
        for(Vagt vagt : selectedFrivillig.getVagter()){
            txaTildelteJobs.appendText(vagt.getTimer() + " timer på " + vagt.getJob().getKode() + "\n");
        }
    }

    private void tagVagtAction() {
        Job selectedJob = (Job) lvwJobs.getSelectionModel().getSelectedItem();
        Frivillig selectedFrivillig = (Frivillig) lvwFrivillige.getSelectionModel().getSelectedItem();
        int timer = Integer.parseInt(txfTimer.getText());
        try{
            Controller.tagVagt(selectedJob, selectedFrivillig, timer);
        }
        catch(RuntimeException exception){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Timeantal overstiger ledige timer hos den frivillige eller tilbageværende timer af jobbet");
            alert.showAndWait();
        }
        selectionChangedFrivillige();
    }
}
