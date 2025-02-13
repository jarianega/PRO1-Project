package opg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class Ex2 extends Application {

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
        Rectangle rectangle = new Rectangle(80, 80, 70, 30);
        pane.getChildren().add(rectangle);
        rectangle.setFill(Color.BLUE);
        rectangle.setStroke(Color.BLUE);

        Text text = new Text(100, 100, "Julie");
        text.setFill(Color.RED);
        pane.getChildren().add(text);
        text.setFont(new Font(24));
    }

}
