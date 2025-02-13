package opg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Ex3 extends Application {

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
        Circle circle = new Circle(200, 200, 100);
        pane.getChildren().add(circle);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);

        Circle eye1 = new Circle(160, 170, 10);
        pane.getChildren().add(eye1);
        eye1.setFill(Color.WHITE);
        eye1.setStroke(Color.BLACK);

        Circle eye2 = new Circle(230, 170, 10);
        pane.getChildren().add(eye2);
        eye2.setFill(Color.WHITE);
        eye2.setStroke(Color.BLACK);

        Line line = new Line();
        pane.getChildren().add(line);
        line.setStartX(160.0f);
        line.setStartY(250.0f);
        line.setEndX(240.0f);
        line.setEndY(250.0f);
        line.setStroke(Color.BLACK);
    }

}
