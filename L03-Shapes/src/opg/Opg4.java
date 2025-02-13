package opg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class Opg4 extends Application {

    @Override
    public void start(Stage stage) {
        Pane root = this.initContent();
        Scene scene = new Scene(root);

        stage.setTitle("Shapes");
        stage.setScene(scene);
        stage.show();
    }

    private Pane initContent() {
        Pane pane = new Pane();
        pane.setPrefSize(400, 400);
        this.drawShapes(pane);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawShapes(Pane pane) {
        Circle hoved = new Circle(200, 100, 50);
        pane.getChildren().add(hoved);
        hoved.setFill(Color.WHITE);
        hoved.setStroke(Color.BLACK);

        Circle ventreØje = new Circle(190, 90, 10);
        pane.getChildren().add(ventreØje);
        ventreØje.setFill(Color.BLACK);

        Circle højreØje = new Circle(230, 90, 10);
        pane.getChildren().add(højreØje);
        højreØje.setFill(Color.BLACK);

        QuadCurve mund = new QuadCurve();
        pane.getChildren().add(mund);
        mund.setStartX(180.0f);
        mund.setStartY(120.0f);
        mund.setEndX(220.0f);
        mund.setEndY(120.0f);
        mund.setControlX(200.0f);
        mund.setControlY(150.0f);

        Line krop = new Line();
        pane.getChildren().add(krop);
        krop.setStartX(200.0f);
        krop.setStartY(150.0f);
        krop.setEndX(200.0f);
        krop.setEndY(300.0f);
        krop.setStroke(Color.BLACK);

        Line arme = new Line();
        pane.getChildren().add(arme);
        arme.setStartX(100.0f);
        arme.setStartY(200.0f);
        arme.setEndX(300.0f);
        arme.setEndY(200.0f);
        arme.setStroke(Color.BLACK);

        Line ventreBen = new Line();
        pane.getChildren().add(ventreBen);
        ventreBen.setStartX(200.0f);
        ventreBen.setStartY(300.0f);
        ventreBen.setEndX(100.0f);
        ventreBen.setEndY(450.0f);
        ventreBen.setStroke(Color.BLACK);

        Line højreBen = new Line();
        pane.getChildren().add(højreBen);
        højreBen.setStartX(200.0f);
        højreBen.setStartY(300.0f);
        højreBen.setEndX(300.0f);
        højreBen.setEndY(450.0f);
        højreBen.setStroke(Color.BLACK);
    }

}
