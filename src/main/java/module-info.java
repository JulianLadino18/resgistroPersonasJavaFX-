module com.example.taller2tabladatos {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.taller2tabladatos to javafx.fxml;
    exports com.example.taller2tabladatos;
}