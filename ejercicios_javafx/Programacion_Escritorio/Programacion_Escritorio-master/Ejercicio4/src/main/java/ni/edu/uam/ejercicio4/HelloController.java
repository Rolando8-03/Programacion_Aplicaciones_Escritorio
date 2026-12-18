package ni.edu.uam.ejercicio4;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class HelloController {

    @FXML
    private TextField txtNota;

    @FXML
    private Label lblCantidad;

    @FXML
    private Label lblNotas;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextArea txtResultado;

    private final GrupoEstudiantes grupo = new GrupoEstudiantes();

    @FXML
    protected void agregarNota() {
        try {
            double nota = Double.parseDouble(txtNota.getText());

            if (nota < 0 || nota > 100) {
                mostrarError("La nota debe estar entre 0 y 100.");
                return;
            }

            if (grupo.agregarNota(nota)) {
                actualizarPantalla();
                txtNota.clear();
                txtNota.requestFocus();

                lblMensaje.setText("Nota agregada correctamente.");
                lblMensaje.setStyle("-fx-text-fill: green;");
            } else {
                mostrarError("Se alcanzó el límite de 50 estudiantes.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese una nota válida.");
        }
    }

    @FXML
    protected void calcular() {
        if (grupo.getCantidad() == 0) {
            mostrarError("Primero debe registrar al menos una nota.");
            return;
        }

        txtResultado.setText(grupo.obtenerEstadisticas());

        lblMensaje.setText("Estadísticas calculadas.");
        lblMensaje.setStyle("-fx-text-fill: green;");
    }

    @FXML
    protected void limpiar() {
        grupo.limpiar();
        txtNota.clear();
        txtResultado.clear();
        lblMensaje.setText("");
        actualizarPantalla();
    }

    private void actualizarPantalla() {
        lblCantidad.setText(
                "Estudiantes registrados: " + grupo.getCantidad()
        );

        lblNotas.setText(
                "Notas: " + Arrays.toString(grupo.getNotas())
        );
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class GrupoEstudiantes {

    private final double[] notas = new double[50];
    private int cantidad = 0;

    public boolean agregarNota(double nota) {
        if (cantidad >= notas.length) {
            return false;
        }

        notas[cantidad] = nota;
        cantidad++;
        return true;
    }

    public String obtenerEstadisticas() {
        double mayor = notas[0];
        double menor = notas[0];
        double suma = 0;
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < cantidad; i++) {
            suma += notas[i];

            if (notas[i] > mayor) {
                mayor = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }

            if (notas[i] >= 60) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        double promedio = suma / cantidad;

        return "Promedio general: " + String.format("%.2f", promedio)
                + "\nNota mayor: " + mayor
                + "\nNota menor: " + menor
                + "\nCantidad de aprobados: " + aprobados
                + "\nCantidad de reprobados: " + reprobados;
    }

    public double[] getNotas() {
        return Arrays.copyOf(notas, cantidad);
    }

    public int getCantidad() {
        return cantidad;
    }

    public void limpiar() {
        Arrays.fill(notas, 0);
        cantidad = 0;
    }
}