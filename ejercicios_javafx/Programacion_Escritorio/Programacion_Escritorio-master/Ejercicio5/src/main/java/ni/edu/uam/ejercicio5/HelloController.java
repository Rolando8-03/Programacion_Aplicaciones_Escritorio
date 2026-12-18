package ni.edu.uam.ejercicio5;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {

    @FXML
    private TextField txtNombre;

    @FXML
    private Label lblCantidad;

    @FXML
    private Label lblMensaje;

    @FXML
    private ListView<String> listaEstudiantes;

    private final GestorEstudiantes gestor = new GestorEstudiantes();

    @FXML
    protected void agregarEstudiante() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre del estudiante.");
            return;
        }

        if (gestor.agregar(nombre)) {
            actualizarLista();
            txtNombre.clear();
            txtNombre.requestFocus();

            lblMensaje.setText("Estudiante agregado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("El estudiante ya está registrado.");
        }
    }

    @FXML
    protected void buscarEstudiante() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre que desea buscar.");
            return;
        }

        int posicion = gestor.buscar(nombre);

        if (posicion >= 0) {
            listaEstudiantes.getSelectionModel().select(posicion);
            listaEstudiantes.scrollTo(posicion);

            lblMensaje.setText(
                    "El estudiante existe en la posición " + (posicion + 1)
            );
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("El estudiante no fue encontrado.");
        }
    }

    @FXML
    protected void eliminarEstudiante() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre que desea eliminar.");
            return;
        }

        if (gestor.eliminar(nombre)) {
            actualizarLista();
            txtNombre.clear();

            lblMensaje.setText("Estudiante eliminado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("El estudiante no existe.");
        }
    }

    @FXML
    protected void limpiar() {
        gestor.limpiar();
        txtNombre.clear();
        lblMensaje.setText("");
        actualizarLista();
    }

    private void actualizarLista() {
        listaEstudiantes.getItems().setAll(gestor.getEstudiantes());

        lblCantidad.setText(
                "Cantidad de estudiantes: " + gestor.getCantidad()
        );
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class GestorEstudiantes {

    private final ArrayList<String> estudiantes = new ArrayList<>();

    public boolean agregar(String nombre) {
        if (buscar(nombre) >= 0) {
            return false;
        }

        estudiantes.add(nombre);
        return true;
    }

    public int buscar(String nombre) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }

    public boolean eliminar(String nombre) {
        int posicion = buscar(nombre);

        if (posicion < 0) {
            return false;
        }

        estudiantes.remove(posicion);
        return true;
    }

    public ArrayList<String> getEstudiantes() {
        return new ArrayList<>(estudiantes);
    }

    public int getCantidad() {
        return estudiantes.size();
    }

    public void limpiar() {
        estudiantes.clear();
    }
}