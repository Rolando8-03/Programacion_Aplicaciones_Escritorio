package ni.edu.uam.practica_13102026;

public class Launcher {
    public static void main(String[] args) {
        Thread trabajador = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Paso " + i);
            }
        });
        trabajador.start();
    }
}
