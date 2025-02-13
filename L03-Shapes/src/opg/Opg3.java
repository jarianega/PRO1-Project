package opg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Opg3 extends Application {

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
        pane.setStyle("-fx-background-color: SkyBlue;");
        this.drawShapes(pane);
        return pane;
    }

    // ------------------------------------------------------------------------

    private void drawShapes(Pane pane) {
        Rectangle hus = new Rectangle(100, 200, 120, 120);
        pane.getChildren().add(hus);
        hus.setFill(Color.RED);

        Rectangle vindue = new Rectangle(120, 220, 40, 40);
        pane.getChildren().add(vindue);
        vindue.setFill(Color.BLACK);

        Circle sol = new Circle(300, 70, 40);
        pane.getChildren().add(sol);
        sol.setFill(Color.YELLOW);
        sol.setStroke(Color.BLACK);

        Polygon tag = new Polygon();
        pane.getChildren().add(tag);
        tag.getPoints().addAll(new Double[]{
                160.0, 100.0,
                80.0, 200.0,
                240.0, 200.0});
        tag.setFill(Color.GREEN);

        Line line = new Line();
        pane.getChildren().add(line);
        line.setStartX(0.0f);
        line.setStartY(320.0f);
        line.setEndX(500.0f);
        line.setEndY(320.0f);
        line.setStroke(Color.BLACK);

        Rectangle græs = new Rectangle(0, 320, 500, 320);
        pane.getChildren().add(græs);
        græs.setFill(Color.GREENYELLOW);
    }

}
