package ni.edu.uam.ejercicio1;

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
    private Label lblNumeros;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextArea txtResultado;

    private final AnalizadorNumeros analizador = new AnalizadorNumeros();

    @FXML
    protected void agregarNumero() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());

            if (analizador.agregar(numero)) {
                lblMensaje.setText("Número agregado correctamente.");
                lblMensaje.setStyle("-fx-text-fill: green;");
                actualizarPantalla();
                txtNumero.clear();
                txtNumero.requestFocus();

                if (analizador.estaCompleto()) {
                    analizarNumeros();
                }
            } else {
                mostrarError("Ya ingresó los 10 números.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese un número entero válido.");
        }
    }

    @FXML
    protected void analizarNumeros() {
        if (!analizador.estaCompleto()) {
            mostrarError("Debe ingresar exactamente 10 números.");
            return;
        }

        txtResultado.setText(analizador.obtenerEstadisticas());
        lblMensaje.setText("Análisis realizado correctamente.");
        lblMensaje.setStyle("-fx-text-fill: green;");
    }

    @FXML
    protected void limpiar() {
        analizador.limpiar();
        txtNumero.clear();
        txtResultado.clear();
        lblMensaje.setText("");
        actualizarPantalla();
        txtNumero.requestFocus();
    }

    private void actualizarPantalla() {
        lblCantidad.setText(
                "Números ingresados: " + analizador.getCantidad() + " de 10"
        );

        lblNumeros.setText(
                "Arreglo: " + Arrays.toString(analizador.getNumeros())
        );
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class AnalizadorNumeros {

    private final int[] numeros = new int[10];
    private int cantidad = 0;

    public boolean agregar(int numero) {
        if (cantidad >= numeros.length) {
            return false;
        }

        numeros[cantidad] = numero;
        cantidad++;
        return true;
    }

    public String obtenerEstadisticas() {
        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        int pares = 0;
        int impares = 0;

        for (int numero : numeros) {
            suma += numero;

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }

            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        double promedio = (double) suma / numeros.length;

        return "Mayor: " + mayor
                + "\nMenor: " + menor
                + "\nPromedio: " + String.format("%.2f", promedio)
                + "\nSuma: " + suma
                + "\nCantidad de pares: " + pares
                + "\nCantidad de impares: " + impares;
    }

    public boolean estaCompleto() {
        return cantidad == numeros.length;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int[] getNumeros() {
        return Arrays.copyOf(numeros, cantidad);
    }

    public void limpiar() {
        Arrays.fill(numeros, 0);
        cantidad = 0;
    }
}