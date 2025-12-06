module com.example.groupjavafx {
    requires javafx.controls;
    requires javafx.graphics;
    requires java.desktop;
    requires java.sql;

    exports game;
    exports entity;
    exports items;
    exports model;
    exports utils;

    opens game to javafx.graphics;
    opens entity to javafx.graphics;
    opens items to javafx.graphics;
    opens model to javafx.graphics;
}