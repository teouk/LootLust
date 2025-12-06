package game;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.input.KeyEvent;
import model.Level;

import java.io.IOException;

/**
 * Main Application
 */
public class Main extends Application {

    private static final int TILE_SIZE = 60;

    private GameEngine engine;
    private GameCanvas gameCanvas;
    private Canvas canvas;

    @Override
    public void start(Stage primaryStage) {
        try {
            // 1. Load Data
            Level level = LevelLoader.loadLevel("src/main/resources/levels/level5.txt");
            engine = new GameEngine(level);
            gameCanvas = new GameCanvas();

            canvas = new Canvas(
                    level.getWidth() * TILE_SIZE,
                    level.getHeight() * TILE_SIZE
            );
            StackPane root = new StackPane(canvas);
            Scene scene = new Scene(root);

            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                engine.handleInput(event.getCode());
                draw();
            });

            AnimationTimer timer = new AnimationTimer() {
                @Override
                public void handle(long now) {
                    engine.tick(now);
                    draw();
                }
            };
            timer.start();

            primaryStage.setTitle("Jewel Chase");
            primaryStage.setScene(scene);
            primaryStage.show();

            draw(); // Initial draw

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to load level: " + e.getMessage());
        }
    }

    /**
     * Delegates drawing to the GameCanvas
     */
    private void draw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        // The render method in GameCanvas handles clearing the screen and drawing everything
        gameCanvas.render(gc, engine);
    }

    public static void main(String[] args) {
        launch(args);
    }
}