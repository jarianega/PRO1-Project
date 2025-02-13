package exercise6;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exercise6 extends Application {

	@Override
	public void start(Stage stage) {
		GridPane root = this.initContent();
		Scene scene = new Scene(root);

		stage.setTitle("Loops");
		stage.setScene(scene);
		stage.show();
	}

	private GridPane initContent() {
		GridPane pane = new GridPane();
		Canvas canvas = new Canvas(300, 200);
		pane.add(canvas, 0, 0);
		this.drawShapes(canvas.getGraphicsContext2D());
		return pane;
	}

	// ------------------------------------------------------------------------

	private void drawShapes(GraphicsContext gc) {
		int y1 = 163; // start point: (x,y1)
		int y2 = 167; // end point: (x,y2)
		for (int i = 0; i < 11; i++) {
		int x = 10 + i * 20;
		String s = String.valueOf(i);
		if(i%5==0){
			gc.strokeLine(x, y1-3, x, y2+3);
			gc.strokeText(s, x,y2+15);
		}
		else{
			gc.strokeLine(x, y1, x, y2);
		}
		}

		gc.strokeLine(10, 165, 235, 165);
		int z = 235;
		int w = 165;
		gc.strokeLine(z, w, z - 10, w - 4);
		gc.strokeLine(z, w, z - 10, w + 4);
	}
}
