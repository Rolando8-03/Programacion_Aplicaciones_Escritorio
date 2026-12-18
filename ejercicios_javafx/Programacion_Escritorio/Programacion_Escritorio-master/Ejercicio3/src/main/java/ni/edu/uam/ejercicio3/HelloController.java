package ni.edu.uam.ejercicio3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class HelloController {

    @FXML
    private TextField txtNumero;

    @FXML
    private Label lblCantidad;

    @FXML
    private Label lblOriginales;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextArea txtResultado;

    private final OrdenadorNumeros ordenador = new OrdenadorNumeros();

    @FXML
    protected void agregarNumero() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());

            if (ordenador.agregar(numero)) {
                actualizarOriginales();
                txtNumero.clear();
                txtNumero.requestFocus();

                lblMensaje.setText("Número agregado correctamente.");
                lblMensaje.setStyle("-fx-text-fill: green;");
            } else {
                mostrarError("Solo puede ingresar 20 números.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese un número entero válido.");
        }
    }

    @FXML
    protected void ordenarNumeros() {
        if (ordenador.getCantidad() == 0) {
            mostrarError("Primero debe ingresar números.");
            return;
        }

        int[] originales = ordenador.getOriginales();
        int[] ordenados = ordenador.ordenarBurbuja();

        txtResultado.setText(
                "Números originales:\n"
                        + Arrays.toString(originales)
                        + "\n\nNúmeros ordenados de menor a mayor:\n"
                        + Arrays.toString(ordenados)
        );

        lblMensaje.setText("Ordenamiento de burbuja finalizado.");
        lblMensaje.setStyle("-fx-text-fill: green;");
    }

    @FXML
    protected void limpiar() {
        ordenador.limpiar();
        txtNumero.clear();
        txtResultado.clear();
        lblMensaje.setText("");
        actualizarOriginales();
    }

    private void actualizarOriginales() {
        lblCantidad.setText("Cantidad: " + ordenador.getCantidad());

        lblOriginales.setText(
                "Originales: " + Arrays.toString(ordenador.getOriginales())
        );
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class OrdenadorNumeros {

    private final int[] numeros = new int[20];
    private int cantidad = 0;

    public boolean agregar(int numero) {
        if (cantidad >= numeros.length) {
            return false;
        }

        numeros[cantidad] = numero;
        cantidad++;
        return true;
    }

    public int[] ordenarBurbuja() {
        int[] ordenados = getOriginales();

        for (int i = 0; i < ordenados.length - 1; i++) {
            for (int j = 0; j < ordenados.length - 1 - i; j++) {
                if (ordenados[j] > ordenados[j + 1]) {
                    int auxiliar = ordenados[j];
                    ordenados[j] = ordenados[j + 1];
                    ordenados[j + 1] = auxiliar;
                }
            }
        }

        return ordenados;
    }

    public int[] getOriginales() {
        return Arrays.copyOf(numeros, cantidad);
    }

    public int getCantidad() {
        return cantidad;
    }

    public void limpiar() {
        Arrays.fill(numeros, 0);
        cantidad = 0;
    }
}