module com.example.groupjavafx {
    requires javafx.controls;
    requires javafx.graphics;
    requires java.desktop;

    exports game;
    exports entity;
    exports Items;
    exports model;
    exports utils;

    opens game to javafx.graphics;
    opens entity to javafx.graphics;
    opens Items to javafx.graphics;
}