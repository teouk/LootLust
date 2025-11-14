module com.example.lootlust {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lootlust to javafx.fxml;
    exports com.example.lootlust;
}