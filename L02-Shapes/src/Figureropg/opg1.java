package Figureropg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.awt.*;

public class opg1 extends Application {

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
        int x=100;
        Color y=Color.YELLOW;
        Circle circle = new Circle(150+x, 100, 70);
        pane.getChildren().add(circle);
        circle.setFill(y);
        circle.setStroke(y);

        Rectangle rectangle = new Rectangle(150+x, 100, 100, 100);
        pane.getChildren().add(rectangle);
        rectangle.setFill(y);
        rectangle.setStroke(y);

        Line line = new Line();
        pane.getChildren().add(line);
        line.setStartX(50.0f+x);
        line.setStartY(50.0f);
        line.setEndX(50.0f+x);
        line.setEndY(100.0f);
        line.setStroke(y);
    }

}
