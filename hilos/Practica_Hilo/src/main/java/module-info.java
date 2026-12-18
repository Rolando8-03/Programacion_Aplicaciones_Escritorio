module ni.edu.uam.practica_hilo {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.practica_hilo to javafx.fxml;
    exports ni.edu.uam.practica_hilo;
}