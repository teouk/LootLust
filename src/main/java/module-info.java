module com.example.groupjavafx {
    requires javafx.controls;
    requires javafx.fxml;

    exports game;
    opens game to javafx.fxml, javafx.graphics;
}