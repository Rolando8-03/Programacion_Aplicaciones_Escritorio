package ni.edu.uam.practica_13102026;

import javafx.application.Application;

public class Launcher {
    Thread trabajador = new Thread(() -> {
        for (int i = 1; i <= 5; i++){
            System.out.println("Paso " + i);
        }
    });
    trabajador.start(); // crea un hilo nuevo
}
