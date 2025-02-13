package ex2;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


public class AddPersonWindow extends Stage {
    public AddPersonWindow() {
        this.initStyle(StageStyle.UTILITY);
        this.initModality(Modality.APPLICATION_MODAL);
        this.setMinHeight(100);
        this.setMinWidth(200);
        this.setResizable(false);

        this.setTitle("New Person");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        this.setScene(scene);

        person = null;
    }

    private Person person;
    private final TextField txfName = new TextField();
    private final TextField txfAge = new TextField();
    private final Label lblStarsName = new Label("**");
    private final Label lblStarsAge = new Label("**");
    private final Label lblError = new Label();

    private void initContent(GridPane pane) {
        pane.setGridLinesVisible(false);
        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(10);

        Label lblName = new Label("Name:");
        pane.add(lblName, 0, 0);
        pane.add(txfName, 1, 0);

        Label lblAge = new Label("Age:");
        pane.add(lblAge, 0, 1);
        pane.add(txfAge, 1, 1);

        HBox box = new HBox();
        pane.add(box, 1, 2);
        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(event -> cancelAction());
        box.getChildren().add(btnCancel);
        Button btnOK = new Button("OK");
        box.getChildren().add(btnOK);
        btnOK.setOnAction(event -> okAction());
        box.setSpacing(20);

        pane.add(lblStarsName, 3, 0);
        lblStarsName.setTextFill(Color.RED);
        lblStarsName.setVisible(false);
        pane.add(lblStarsAge, 3, 1);
        lblStarsAge.setTextFill(Color.RED);
        lblStarsAge.setVisible(false);
        HBox boxError = new HBox();
        pane.add(boxError, 0, 3, 2, 1);
        boxError.getChildren().add(lblError);
        lblError.setVisible(false);
        lblError.setTextFill(Color.RED);
    }

    private void cancelAction() {
        person = null;
        this.close();
    }

    private void okAction() {
        try {
            if (txfName.getText().isEmpty()) {
                throw new EmptyTextFieldException(EmptyTextFieldException.TextFieldType.NAME);
            }
            if(txfAge.getText().isEmpty()){
                throw new EmptyTextFieldException(EmptyTextFieldException.TextFieldType.AGE);
            }
            String name = txfName.getText();
            int age = Integer.parseInt(txfAge.getText());
            if(age < 0){
                throw new NegativIntegerException();
            }
            person = new Person(name, age);
            this.close();
        } catch (EmptyTextFieldException exception) {
            if(exception.getType() == EmptyTextFieldException.TextFieldType.NAME){
                lblStarsName.setVisible(true);
            }
            if(exception.getType() == EmptyTextFieldException.TextFieldType.AGE){
                lblStarsAge.setVisible(true);
            }
            lblError.setText("Text field is empty");
            lblError.setVisible(true);
        } catch (NumberFormatException exception) {
            lblStarsAge.setVisible(true);
            lblError.setText("Text field does not contain an integer");
            lblError.setVisible(true);
        }
        catch (NegativIntegerException exception){
            lblStarsAge.setVisible(true);
            lblError.setText("Text field contains a negative integer");
            lblError.setVisible(true);
        }
    }

    public Person getPerson() {
        return person;
    }
}
