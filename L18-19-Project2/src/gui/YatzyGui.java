package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.YatzyDice;

public class YatzyGui extends Application {
    private YatzyDice dice = new YatzyDice();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Yatzy");
        GridPane pane = new GridPane();
        this.initContent(pane);

        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    // -------------------------------------------------------------------------

    // Shows the face values of the 5 dice.
    private final TextField[] txfValues = new TextField[5];
    // Shows the hold status of the 5 dice.
    private final CheckBox[] cbxHolds = new CheckBox[5];
    // Shows the obtained results.
    // For results not set yet, the possible result of 
    // the actual face values of the 5 dice are shown.
    private final TextField[] txfResults = new TextField[15];
    // Shows points in sums, bonus and total.
    private final TextField txfSumSame = new TextField(), txfBonus = new TextField(),
            txfSumOther = new TextField(), txfTotal = new TextField();
    private int counterRoll = 1;
    private Button btnRoll = new Button("Roll " + counterRoll);
    private boolean[] isHoldSelected = {false, false, false, false, false};

    private void initContent(GridPane pane) {
        // pane.setGridLinesVisible(true);
        pane.setPadding(new Insets(10));
        pane.setHgap(10);
        pane.setVgap(10);

        // ---------------------------------------------------------------------

        GridPane dicePane = new GridPane();
        pane.add(dicePane, 0, 0);
        // dicePane.setGridLinesVisible(true);
        dicePane.setPadding(new Insets(10));
        dicePane.setHgap(10);
        dicePane.setVgap(10);
        dicePane.setStyle("-fx-border-color: black");

        int prefHW = 100;
        for (int i = 0; i < 5; i++) {
            // add txfValues
            txfValues[i] = new TextField();
            dicePane.add(txfValues[i], i, 0);
            txfValues[i].setPrefHeight(prefHW);
            txfValues[i].setPrefWidth(prefHW);
            txfValues[i].setFont(Font.font(50));
            txfValues[i].setEditable(false);
            txfValues[i].setFocusTraversable(false);

            // add chbHolds
            cbxHolds[i] = new CheckBox("Hold");
            dicePane.add(cbxHolds[i], i, 1);
            cbxHolds[i].setDisable(true);
            int finalI = i;
            cbxHolds[i].setOnAction(event -> holdsAction(finalI));
        }

        dicePane.add(btnRoll, 3, 2);
        btnRoll.setPrefWidth(100);
        btnRoll.setOnAction(event -> rollAction());

        // ---------------------------------------------------------------------

        GridPane scorePane = new GridPane();
        pane.add(scorePane, 0, 1);
        // scorePane.setGridLinesVisible(true);
        scorePane.setPadding(new Insets(10));
        scorePane.setVgap(5);
        scorePane.setHgap(10);
        scorePane.setStyle("-fx-border-color: black");
        int w = 50; // width of the text fields

        // add labels for results, add txfResults,
        // add labels and text fields for sums, bonus and total.
        String[] resultName = {"1's", "2's", "3's", "4's", "5's", "6's", "One Pair", "Two Pairs", "Three-same",
                "Four-same", "Full House", "Small Str.", "Large Str.", "Chance", "Yatzy"};

        int prefW = 60;

        for (int i = 0; i < txfResults.length; i++) {
            txfResults[i] = new TextField();
            txfResults[i].setPrefWidth(prefW);
            txfResults[i].setEditable(false);
            txfResults[i].setFocusTraversable(false);
            txfResults[i].setOnMouseClicked(event -> this.mouseClicked(event));
            Label resultText = new Label(resultName[i]);
            if (i < 6) {
                scorePane.add(txfResults[i], 1, i);
                scorePane.add(resultText, 0, i);
            } else {
                scorePane.add(txfResults[i], 1, i + 1);
                scorePane.add(resultText, 0, i + 1);
            }
        }

        Label sumSame = new Label("Sum");
        scorePane.add(sumSame, 2, 5);
        scorePane.add(txfSumSame, 3, 5);
        txfSumSame.setPrefWidth(prefW);

        Label bonus = new Label("Bonus");
        scorePane.add(bonus, 2, 6);
        scorePane.add(txfBonus, 3, 6);
        txfBonus.setPrefWidth(prefW);

        Label sumOther = new Label("Sum");
        scorePane.add(sumOther, 2, 15);
        scorePane.add(txfSumOther, 3, 15);
        txfSumOther.setPrefWidth(prefW);

        Label total = new Label("Total");
        scorePane.add(total, 2, 16);
        scorePane.add(txfTotal, 3, 16);
        txfTotal.setPrefWidth(prefW);
    }

    // -------------------------------------------------------------------------

    // Create an action method for btnRoll's action.
    // Hint: Create small helper methods to be used in the action method.

    private void rollAction() {
        dice.throwDice(isHoldSelected);
        for (int i = 0; i < txfValues.length; i++) {
            txfValues[i].setText("" + dice.getValues()[i]);
        }

        if (counterRoll == 1) {
            toggleHolds(false);
        }

        if (counterRoll < 3) {
            counterRoll++;
            btnRoll.setText("Roll " + counterRoll);
        } else {
            btnRoll.setDisable(true);
            updateResults();
        }
    }

    private void toggleHolds(boolean toggle) {
        for (int i = 0; i < cbxHolds.length; i++) {
            cbxHolds[i].setDisable(toggle);
        }
    }

    private void updateResults() {
        for (int i = 0; i < txfResults.length; i++) {
            if (!txfResults[i].getStyle().equals("-fx-background-color: yellow")) {
                txfResults[i].setText("" + dice.getResults()[i]);
            }
        }
    }

    private void holdsAction(int i) {
        isHoldSelected[i] = true;
        cbxHolds[i].setDisable(true);
    }

    // -------------------------------------------------------------------------

    // Create a method for mouse click on one of the text fields in txfResults.
    // Hint: Create small helper methods to be used in the mouse click method.

    private void mouseClicked(MouseEvent event) {
        TextField txf = (TextField) event.getSource();
        if(!txf.getText().isEmpty()){
            txf.setStyle("-fx-background-color: yellow");
            resetNotChosen();
            getSum();
        }
    }

    private void resetNotChosen(){
        // checkboxes
        for (int i = 0; i < cbxHolds.length; i++) {
            cbxHolds[i].setSelected(false);
            isHoldSelected[i] = false;
        }

        // button and counter
        btnRoll.setDisable(false);
        counterRoll = 1;
        btnRoll.setText("Roll " + counterRoll);

        // textfields
        clearTxf();

        // checkboxes disabled before first roll
        toggleHolds(true);
    }

    private void clearTxf() {
        for (int i = 0; i < txfResults.length; i++) {
            if (!txfResults[i].getStyle().equals("-fx-background-color: yellow")) {
                txfResults[i].clear();
            }
        }
        for (int j = 0; j < txfValues.length; j++) {
            txfValues[j].clear();
        }
    }

    private void getSum() {
        int sumSame = 0;
        int sumOther = 0;
        for (int i = 0; i < txfResults.length; i++) {
            if (i < 6 && txfResults[i].getStyle().equals("-fx-background-color: yellow")) {
                sumSame += Integer.parseInt(txfResults[i].getText());
            } else if (txfResults[i].getStyle().equals("-fx-background-color: yellow")) {
                sumOther += Integer.parseInt(txfResults[i].getText());
            }
            txfSumSame.setText("" + sumSame);
            txfSumOther.setText("" + sumOther);
            updateBonus(sumSame);
            updateTotal();
        }
    }

    private void updateBonus(int sumSame) {
        if (sumSame >= 63) {
            txfBonus.setText("50");
        } else {
            txfBonus.setText("0");
        }
    }

    private void updateTotal() {
        int sumSame = Integer.parseInt(txfSumSame.getText());
        int sumOther = Integer.parseInt(txfSumOther.getText());
        int bonus = Integer.parseInt(txfBonus.getText());
        int total = sumSame + sumOther + bonus;
        txfTotal.setText("" + total);
    }
}
