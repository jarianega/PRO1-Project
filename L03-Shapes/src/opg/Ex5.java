package opg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Ex5 extends Application {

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
        Circle circle1 = new Circle(100, 100, 50);
        pane.getChildren().add(circle1);
        circle1.setFill(Color.TRANSPARENT);
        circle1.setStroke(Color.BLUE);
        circle1.setStrokeWidth(5);

        Circle circle2 = new Circle(200, 100, 50);
        pane.getChildren().add(circle2);
        circle2.setFill(Color.TRANSPARENT);
        circle2.setStroke(Color.BLACK);
        circle2.setStrokeWidth(5);

        Circle circle3 = new Circle(300, 100, 50);
        pane.getChildren().add(circle3);
        circle3.setFill(Color.TRANSPARENT);
        circle3.setStroke(Color.RED);
        circle3.setStrokeWidth(5);

        Circle circle4 = new Circle(150, 150, 50);
        pane.getChildren().add(circle4);
        circle4.setFill(Color.TRANSPARENT);
        circle4.setStroke(Color.YELLOW);
        circle4.setStrokeWidth(5);

        Circle circle5 = new Circle(250, 150, 50);
        pane.getChildren().add(circle5);
        circle5.setFill(Color.TRANSPARENT);
        circle5.setStroke(Color.GREEN);
        circle5.setStrokeWidth(5);
    }

}
