package ni.edu.uam.ejercicio2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class HelloController {

    @FXML
    private TextField txtNumero;

    @FXML
    private TextField txtBuscar;

    @FXML
    private Label lblArreglo;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextArea txtResultado;

    private final BuscadorArreglo buscador = new BuscadorArreglo();

    @FXML
    protected void agregarNumero() {
        try {
            int numero = Integer.parseInt(txtNumero.getText());

            if (buscador.agregar(numero)) {
                lblArreglo.setText(
                        "Arreglo: " + Arrays.toString(buscador.getNumeros())
                );

                lblMensaje.setText(
                        "Número agregado. Cantidad: " + buscador.getCantidad()
                );
                lblMensaje.setStyle("-fx-text-fill: green;");
                txtNumero.clear();
                txtNumero.requestFocus();
            } else {
                mostrarError("El arreglo ya contiene 10 números.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese un número entero válido.");
        }
    }

    @FXML
    protected void buscarNumero() {
        try {
            if (buscador.getCantidad() == 0) {
                mostrarError("Primero debe agregar números al arreglo.");
                return;
            }

            int numero = Integer.parseInt(txtBuscar.getText());
            ResultadoBusqueda resultado = buscador.buscar(numero);

            if (resultado.existe()) {
                txtResultado.setText(
                        "El número " + numero + " sí existe."
                                + "\nPosición o posiciones: "
                                + resultado.getPosiciones()
                                + "\nCantidad de veces que aparece: "
                                + resultado.getCantidad()
                );
            } else {
                txtResultado.setText(
                        "El número " + numero + " no existe en el arreglo."
                );
            }

            lblMensaje.setText("Búsqueda finalizada.");
            lblMensaje.setStyle("-fx-text-fill: green;");

        } catch (NumberFormatException e) {
            mostrarError("Ingrese un número válido para buscar.");
        }
    }

    @FXML
    protected void limpiar() {
        buscador.limpiar();
        txtNumero.clear();
        txtBuscar.clear();
        txtResultado.clear();
        lblArreglo.setText("Arreglo: []");
        lblMensaje.setText("");
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class BuscadorArreglo {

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

    public ResultadoBusqueda buscar(int numeroBuscado) {
        int veces = 0;
        StringBuilder posiciones = new StringBuilder();

        for (int i = 0; i < cantidad; i++) {
            if (numeros[i] == numeroBuscado) {
                veces++;

                if (!posiciones.isEmpty()) {
                    posiciones.append(", ");
                }

                posiciones.append(i + 1);
            }
        }

        return new ResultadoBusqueda(
                veces > 0,
                veces,
                posiciones.toString()
        );
    }

    public int[] getNumeros() {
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

class ResultadoBusqueda {

    private final boolean existe;
    private final int cantidad;
    private final String posiciones;

    public ResultadoBusqueda(
            boolean existe,
            int cantidad,
            String posiciones
    ) {
        this.existe = existe;
        this.cantidad = cantidad;
        this.posiciones = posiciones;
    }

    public boolean existe() {
        return existe;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getPosiciones() {
        return posiciones;
    }
}