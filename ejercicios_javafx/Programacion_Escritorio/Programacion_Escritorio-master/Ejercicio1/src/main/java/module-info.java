module ni.edu.uam.ejercicio1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ejercicio1 to javafx.fxml;
    exports ni.edu.uam.ejercicio1;
}