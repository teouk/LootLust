package game;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.scene.input.KeyEvent;
import model.Level;
import player.PlayerProfile;
import player.PlayerProfileManager;

import java.io.File;
import java.io.IOException;
import java.util.List;

import highscores.HSTable;
import highscores.ScoreEntry;
import utils.SaveManager;


/**
 * Main class of the game.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public class Main extends Application {
    /**
     * Tiles are 60x60 pixels.
     */
    private static final int TILE_SIZE = 60;
    /**
     * List of level files.
     */
    private static final String[] LEVEL_FILES = {
            "src/main/resources/levels/level1.txt",
            "src/main/resources/levels/level2.txt",
            "src/main/resources/levels/level3.txt",
            "src/main/resources/levels/level4.txt",
            "src/main/resources/levels/level5.txt",
            "src/main/resources/levels/ItemTesting.txt"
    };
    /**
     * Window width size.
     */
    private static final int WINDOW_WIDTH = 1024;
    /**
     * Window height size.
     */
    private static final int WINDOW_HEIGHT = 768;
    /**
     * Primary stage of the application.
     */
    private Stage primaryStage;
    /**
     * Referencing to player profile manager class.
     */
    private PlayerProfileManager playerProfileManager;
    /**
     * Referencing to the current player profile.
     */
    private PlayerProfile currentPlayerProfile;
    /**
     * The game engine.
     */
    private GameEngine engine;
    /**
     * The game canvas.
     */
    private GameCanvas gameCanvas;
    /**
     * Canvas for the game overlay.
     */
    private Canvas canvas;
    /**
     * Animation timer for the game loop.
     */
    private AnimationTimer gameLoop;
    /**
     * Label for the score.
     */
    private Label scoreLabel;
    /**
     * Label for the time.
     */
    private Label timeLabel;
    /**
     * Index of the current level.
     */
    private int currentLevelIndex = 0;
    /**
     * Store to pass to checkGameState.
     */
    private StackPane gameStack;

    /**
     * Starts the application.
     *
     * @param primaryStage Stage to display the application on.
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.playerProfileManager = new PlayerProfileManager();
        this.gameCanvas = new GameCanvas();

        primaryStage.setFullScreenExitHint("");
        primaryStage.setTitle("Jewel Chase Group 22");
        showMainMenu();

        primaryStage.setOnCloseRequest(e -> {
            if (engine != null && currentPlayerProfile != null) {
                ensureSaveFolderExists();
                String saveFile = getSaveFileForCurrentPlayer();
                SaveManager.saveGame(engine, saveFile);
                System.out.println("Auto-saved game on exit.");
            }
        });

        primaryStage.show();
    }

    /**
     * Shows the main menu with a list of profiles,
     * a button to delete profiles, buttons
     * to start a new game or load a saved game.
     */
    private void showMainMenu() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(50));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c3e50;");
        root.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        //Profile selector
        Text title = createTitle();
        ComboBox<String> profileSelector = new ComboBox<>();
        refreshProfileList(profileSelector);
        profileSelector.setPromptText("Select Profile");

        HBox profileRow = getHBox(profileSelector);

        //Level selector
        ComboBox<String> levelSelector = new ComboBox<>();
        levelSelector.setPromptText("Select Level");
        //Disable level selector until a profile is selected
        levelSelector.setDisable(true);

        // Update Level Selector when Profile is changed
        profileSelector.setOnAction(e -> {
            String selected = profileSelector.getValue();
            if (selected != null) {
                currentPlayerProfile
                        = playerProfileManager.selectProfile(selected);
                levelSelector.setDisable(false);
                updateLevelSelector(levelSelector);
            }
        });
        HBox newProfileBox = createNewProfileBox(profileSelector);
        VBox buttonsBox = createMenuButtons();

        root.getChildren().addAll(title, profileRow,
                newProfileBox, buttonsBox);
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
    }

    /**
     * Creates an HBox containing a ComboBox for profile selection
     * and a button to delete the selected profile.
     * @param profileSelector the ComboBox containing
     *                       the list of profiles to select from
     * @return an HBox containing the profile selector
     * and delete button aligned at the centre
     */
    private HBox getHBox(ComboBox<String> profileSelector) {
        Button deleteBtn = new Button("Delete");

        deleteBtn.setOnAction(e -> {
            String selected = profileSelector.getValue();
            if (selected == null) {
                new Alert(Alert.AlertType.WARNING,
                        "Select a profile to delete!").show();
                return;
            }

            playerProfileManager.removeProfile(selected);
            playerProfileManager.saveProfiles();
            currentPlayerProfile = null;
            refreshProfileList(profileSelector);
            profileSelector.setValue(null);
            profileSelector.setPromptText("Select Profile");
        });
        HBox profileRow = new HBox(10, profileSelector, deleteBtn);
        profileRow.setAlignment(Pos.CENTER);
        return profileRow;
    }

    /**
     * Returns the file path used to store the save data for the currently
     * selected player profile. Each profile has its own save file located
     * inside the "data/saves/" directory, named using the player's name.
     *
     * <p>For example, if the active profile is named "Alice", this method
     * returns:
     * data/saves/Alice.sav
     *
     * @return the save file path for the current player's profile, or
     * {@code null} if no profile is currently selected.
     */
    private String getSaveFileForCurrentPlayer() {
        if (currentPlayerProfile == null) {
            return null;
        }
        return "data/saves/" + currentPlayerProfile.getPlayerName() + ".sav";
    }

    /**
     * Attempts to load a previously saved game for the currently selected
     * player profile. This method restores the {@link GameEngine},
     * recreates the canvas and game stack, rebuilds the game scene, and
     * starts a new game loop.
     * <p>
     * The save file used is determined by the player's profile name and
     * is located inside the {@code data/saves/} directory. If the save file
     * does not exist or cannot be loaded, the method returns {@code false}.
     * <p>
     * On successful load, the primary stage is updated to display the
     * restored game scene, and the method returns {@code true}.
     */
    private void loadSavedGame() {
        if (currentPlayerProfile == null) {
            System.out.println("No profile selected — cannot load save.");
            return;
        }

        String saveFile = getSaveFileForCurrentPlayer();
        GameEngine loaded = SaveManager.loadGame(saveFile);

        if (loaded == null) {
            System.out.println("No valid save found for "
                    + currentPlayerProfile.getPlayerName());
            return;
        }

        engine = loaded;

        // Recreate required structures
        canvas = new Canvas(
                engine.getLevel().getWidth() * TILE_SIZE,
                engine.getLevel().getHeight() * TILE_SIZE
        );
        gameStack = new StackPane();

        // Build scene and loop
        Scene scene = createGameScene();
        setupGameLoop(scene);
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);

        System.out.println("Game loaded for "
                + currentPlayerProfile.getPlayerName() + "!");

    }


    /**
     * Ensures that the game's save directory ("data/saves") exists.
     * If the directory does not already exist, it is automatically created.
     * This prevents file I/O errors when attempting to save game data
     * for a player profile.
     * The method performs no action if the directory already exists.
     */
    private void ensureSaveFolderExists() {
        File dir = new File("data/saves");
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }


    /**
     * Updates the level selector with the highest available level.
     *
     * @param levelSelector ComboBox to update.
     */
    private void updateLevelSelector(ComboBox<String> levelSelector) {
        levelSelector.getItems().clear();
        int maxLevelIndex = currentPlayerProfile.getHighestLevel();

        // Cap the total number of files
        if (maxLevelIndex >= LEVEL_FILES.length) {
            maxLevelIndex = LEVEL_FILES.length - 1;
        }

        for (int i = 0; i <= maxLevelIndex; i++) {
            levelSelector.getItems().add("Level " + (i + 1));
        }
        // Default to the highest available level
        levelSelector.getSelectionModel().select(maxLevelIndex);
    }

    /**
     * Creates the title text.
     *
     * @return the title text.
     */
    private Text createTitle() {
        Text title = new Text("JEWEL CHASE");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        title.setFill(Color.GOLD);
        return title;
    }

    /**
     * Creates a box containing a text field for entering a new profile name
     * and a button to create it.
     *
     * @param profileSelector ComboBox containing the profiles.
     * @return the box.
     */
    private HBox createNewProfileBox(ComboBox<String> profileSelector) {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER);
        TextField nameInput = new TextField();
        nameInput.setPromptText("Enter new name");

        Button createProfileBtn = new Button("Create");
        createProfileBtn.setOnAction(e -> {
            String name = nameInput.getText().trim();
            if (!name.isEmpty()) {
                playerProfileManager.addProfile(name, name);
                refreshProfileList(profileSelector);
                profileSelector.setValue(name);
                nameInput.clear();
            }
        });
        box.getChildren().addAll(nameInput, createProfileBtn);
        return box;
    }

    /**
     * Creates the buttons for the main menu.
     *
     * @return the buttons.
     */
    private VBox createMenuButtons() {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);
        Button playBtn = createStyledButton("PLAY");
        playBtn.setOnAction(e -> {
            if (currentPlayerProfile == null) {
                return;
            }
            showLevelSelectScreen();
        });
        Button continueBtn = createStyledButton("CONTINUE");

        continueBtn.setOnAction(e -> {
            String saveFile = getSaveFileForCurrentPlayer();
            if (!new File(saveFile).exists()) {
                new Alert(Alert.AlertType.INFORMATION,
                        "No saved game found for this profile.").show();
                return;
            }
            loadSavedGame();
        });

        Button exitBtn = createStyledButton("EXIT");
        exitBtn.setOnAction(e -> primaryStage.close());
        box.getChildren().addAll(playBtn, continueBtn, exitBtn);
        return box;
    }

    /**
     * Shows the Level Select screen.
     * The player can choose a level
     * (up to the highest unlocked) and view highscores.
     */
    private void showLevelSelectScreen() {

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #2c3e50;");
        root.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        // Title
        Text title = new Text("SELECT LEVEL");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        title.setFill(Color.GOLD);

        // List of levels
        ListView<String> levelList = new ListView<>();
        levelList.setPrefWidth(200);
        levelList.setPrefHeight(300);

        int maxUnlocked = currentPlayerProfile.getHighestLevel();

        // Cap at number of existing levels
        if (maxUnlocked >= LEVEL_FILES.length) {
            maxUnlocked = LEVEL_FILES.length - 1;
        }

        for (int i = 0; i <= maxUnlocked; i++) {
            levelList.getItems().add("Level " + (i + 1));
        }

        // Highscore list
        ListView<String> highscoresList = new ListView<>();
        highscoresList.setPrefWidth(300);
        highscoresList.setPrefHeight(300);

        final int[] selectedLevelIndex = {-1};

        // When a level is selected, load highscores
        levelList.getSelectionModel().selectedIndexProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal.intValue() >= 0) {
                        selectedLevelIndex[0] = newVal.intValue();
                        updateHighscoresList(highscoresList,
                                selectedLevelIndex[0]);
                    }
                });

        // Buttons
        Button playButton = createStyledButton("PLAY LEVEL");
        playButton.setOnAction(e -> {
            if (selectedLevelIndex[0] >= 0) {
                startGame(selectedLevelIndex[0]);
            } else {
                new Alert(Alert.AlertType.WARNING,
                        "Select a level first!").show();
            }
        });

        Button backButton = createStyledButton("BACK");
        backButton.setOnAction(e -> showMainMenu());

        VBox buttons = new VBox(10, playButton, backButton);
        buttons.setAlignment(Pos.CENTER);

        HBox contentLayout = new HBox(40, levelList, highscoresList, buttons);
        contentLayout.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, contentLayout);

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
    }

    /**
     * Updates the highscore list for a selected level.
     *
     * @param list       ListView to update.
     * @param levelIndex Index of the selected level.
     */
    private void updateHighscoresList(ListView<String> list, int levelIndex) {
        list.getItems().clear();

        // Text-file-based highscores
        HSTable table = HSTable.loadForLevel(levelIndex + 1);
        List<ScoreEntry> scores = table.getTopScores();

        if (scores.isEmpty()) {
            list.getItems().add("No highscores yet.");
            return;
        }

        for (ScoreEntry s : scores) {
            list.getItems().add(s.playerName() + " - " + s.score());
        }
    }

    /**
     * Creates a styled button with a red background and white text.
     *
     * @param text Button text.
     * @return the styled button.
     */
    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; "
                + "-fx-font-size: 14px; -fx-font-weight: bold;");
        btn.setPrefWidth(150);
        btn.setPrefHeight(40);
        return btn;
    }

    /**
     * Styles the label with a white text and a bold font.
     *
     * @param lbl Label to style.
     */
    private void styleLabel(Label lbl) {
        lbl.setTextFill(Color.WHITE);
        lbl.setFont(Font.font("Verdana", FontWeight.BOLD, 14));
    }

    /**
     * Refreshes the combobox with the list of profiles.
     *
     * @param box ComboBox to refresh.
     */
    private void refreshProfileList(ComboBox<String> box) {
        box.getItems().clear();
        List<PlayerProfile> profiles = playerProfileManager.listProfiles();
        for (PlayerProfile p : profiles) {
            box.getItems().add(p.getPlayerName());
        }
    }

    /**
     * Selects the profile from the combobox
     * and updates the currentPlayerProfile.
     *
     * @param box ComboBox containing the profiles.
     * @return true if the profile was successfully selected, false otherwise.
     */
    private boolean selectProfile(ComboBox<String> box) {
        String selectedName = box.getValue();
        if (selectedName == null) {
            new Alert(Alert.AlertType.WARNING,
                    "Please select a profile first!").show();
            return false;
        }
        currentPlayerProfile = playerProfileManager.selectProfile(selectedName);
        return currentPlayerProfile != null;
    }

    /**
     * Creates the overlay buttons for the 'game over' overlay.
     *
     * @param won true if the player won, false otherwise.
     * @return the overlay buttons.
     */
    private HBox createOverlayButtons(boolean won) {
        HBox buttons = new HBox(15);
        buttons.setAlignment(Pos.CENTER);

        if (won && currentLevelIndex < LEVEL_FILES.length - 1) {
            Button nextLevelBtn = createStyledButton("Next Level");
            nextLevelBtn.setOnAction(e -> startGame(currentLevelIndex + 1));
            buttons.getChildren().add(nextLevelBtn);
        }

        Button restartBtn = createStyledButton("Restart Level");
        restartBtn.setOnAction(e -> startGame(currentLevelIndex));

        Button menuBtn = createStyledButton("Main Menu");
        menuBtn.setOnAction(e -> showMainMenu());

        buttons.getChildren().addAll(restartBtn, menuBtn);
        return buttons;
    }

    /**
     * Shows the game over overlay with the specified message.
     *
     * @param won true if the player won, false otherwise.
     */
    private void showGameOverOverlay(boolean won) {
        VBox overlay = new VBox(20);
        overlay.setAlignment(Pos.CENTER);
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");

        Text message = new Text(won ? "YOU WON!" : "YOU LOST!");
        message.setFont(Font.font("Verdana", FontWeight.BOLD, 50));
        message.setFill(won ? Color.LIMEGREEN : Color.RED);
        message.setStroke(Color.BLACK);
        message.setStrokeWidth(2);

        Text scoreText = new Text("Final Score: "
                + engine.getLevel().getPlayer().getScore());
        scoreText.setFont(Font.font("Arial", 30));
        scoreText.setFill(Color.WHITE);

        HBox buttons = createOverlayButtons(won);
        overlay.getChildren().addAll(message, scoreText, buttons);
        gameStack.getChildren().add(overlay);
    }

    /**
     * Starts the game with the specified level.
     *
     * @param levelIndex index of the level to start with.
     */
    private void startGame(int levelIndex) {
        if (levelIndex < 0 || levelIndex >= LEVEL_FILES.length) {
            System.out.println("Level does not exist!");
            return;
        }
        currentLevelIndex = levelIndex;
        // Initialise the game engine and canvas for the current level.
        try {
            initializeGameEngine();
            Scene scene = createGameScene();
            setupGameLoop(scene);

            primaryStage.setScene(scene);
            primaryStage.setFullScreen(true);
        } catch (IOException e) {
            e.fillInStackTrace();
            // Handle exception and shows the error message.
            new Alert(Alert.AlertType.ERROR,
                    "Failed to load level").show();
        }
    }

    /**
     * Initialises the game engine for the current level.
     * It loads the level data, creates a new instance of the game engine,
     * and sets up the game canvas with level's width and height.
     *
     * @throws IOException if there is an error while loading the level data.
     */
    private void initializeGameEngine() throws IOException {
        Level level = LevelLoader.loadLevel(LEVEL_FILES[currentLevelIndex]);
        engine = new GameEngine(level);
        engine.setCurrentLevelPath(LEVEL_FILES[currentLevelIndex]);
        canvas = new Canvas(level.getWidth()
                * TILE_SIZE, level.getHeight() * TILE_SIZE);

    }

    /**
     * Handles rendering of the game's graphical components on the canvas.
     */
    private void render() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gameCanvas.render(gc, engine);
    }

    /**
     * It creates the game scene.
     *
     * @return game scene.
     */
    private Scene createGameScene() {
        BorderPane gameRoot = new BorderPane();
        gameRoot.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        gameRoot.setStyle("-fx-background-color:"
                + " linear-gradient(to bottom right, #0f0c29, #302b63, #24243e);");
        gameRoot.setTop(createHUD());

        gameStack = new StackPane();
        gameStack.getChildren().add(canvas);
        gameRoot.setCenter(gameStack);

        return new Scene(gameRoot);
    }

    /**
     * Creates a hud with a specified style.
     *
     * @return hud for the game.
     */
    private HBox createHUD() {
        HBox hud = new HBox(30);
        hud.setPadding(new Insets(10));
        hud.setStyle("-fx-background-color: #34495e;");
        hud.setAlignment(Pos.CENTER);

        Label nameLabel = new Label("Player: "
                + currentPlayerProfile.getPlayerName());
        scoreLabel = new Label("Score: 0");
        timeLabel = new Label("Time: 0");
        Label levelLabel = new Label("Level: "
                + (currentLevelIndex + 1));
        styleLabel(nameLabel);
        styleLabel(scoreLabel);
        styleLabel(timeLabel);
        styleLabel(levelLabel);

        hud.getChildren().addAll(nameLabel, scoreLabel, timeLabel, levelLabel);
        return hud;
    }

    /**
     * It updates the HUD with the current score and time remaining.
     */
    private void updateHUD() {
        if (engine != null && engine.getLevel() != null) {
            scoreLabel.setText("Score: "
                    + engine.getLevel().getPlayer().getScore());
            timeLabel.setText("Time: "
                    + (int) engine.getTimeRemaining());
            if (engine.getTimeRemaining() <= 10) {
                timeLabel.setTextFill(Color.RED);
            } else {
                timeLabel.setTextFill(Color.WHITE);
            }
        }
    }

    /**
     * It creates the game loop.
     *
     * @param scene Scene to add the event filter to.
     */
    private void setupGameLoop(Scene scene) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {

            switch (event.getCode()) {
                case F5 -> {
                    String saveFile = getSaveFileForCurrentPlayer();
                    SaveManager.saveGame(engine, saveFile);
                    System.out.println("Game saved for "
                            + currentPlayerProfile.getPlayerName());
                }
                case F9 -> loadSavedGame();


                default -> engine.handleInput(event.getCode());
            }
        });

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                engine.tick(now);
                render();
                updateHUD();
                checkGameState();
            }
        };
        gameLoop.start();
    }

    /**
     * These methods act as helper to check if the game is won or lost.
     */
    private void checkGameState() {
        GameEngine.GameState state = engine.getState();

        if (state == GameEngine.GameState.WON) {
            gameLoop.stop();
            int levelNumber = currentLevelIndex + 1; // 1-based level numbering
            String playerName = currentPlayerProfile.getPlayerName();
            int finalScore = engine.getLevel().getPlayer().getScore();
            HSTable.submitScore(levelNumber, playerName, finalScore);
            currentPlayerProfile.updateHighestLevel(currentLevelIndex + 1);
            playerProfileManager.saveProfiles();
            showGameOverOverlay(true);
        } else if (state == GameEngine.GameState.LOST) {
            gameLoop.stop();
            showGameOverOverlay(false);
        }
    }

    /**
     * Main method that runs the application.
     *
     * @param args command line arguments.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
