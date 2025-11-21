module com.example.groupjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports game;
    opens game to javafx.fxml, javafx.graphics;
}