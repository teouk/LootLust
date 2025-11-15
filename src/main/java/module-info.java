module com.example.groupjavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.groupjavafx to javafx.fxml;
    exports com.example.groupjavafx;
}