module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.game2048 to javafx.fxml;
    opens com.game2048.view to javax.fxml;

    exports com.game2048.controller;
    exports com.game2048.model;
    exports com.game2048.view;
}