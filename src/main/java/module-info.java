module com.example.reakcnicudlik {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.reakcnicudlik to javafx.fxml;
    exports com.example.reakcnicudlik;
}