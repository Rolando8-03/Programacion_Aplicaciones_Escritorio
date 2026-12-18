package ni.edu.uam.ejercicio6;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML
    private Label lblCantidad;

    @FXML
    private Label lblMensaje;

    @FXML
    private ListView<Contacto> listaContactos;

    private final AgendaContactos agenda = new AgendaContactos();

    @FXML
    protected void agregarContacto() {
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            mostrarError("Complete el nombre, teléfono y correo.");
            return;
        }

        Contacto contacto = new Contacto(nombre, telefono, correo);

        if (agenda.agregar(contacto)) {
            actualizarLista();
            limpiarCampos();

            lblMensaje.setText("Contacto agregado correctamente.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("Ya existe un contacto con ese nombre.");
        }
    }

    @FXML
    protected void buscarContacto() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre que desea buscar.");
            return;
        }

        Contacto contacto = agenda.buscar(nombre);

        if (contacto != null) {
            txtTelefono.setText(contacto.getTelefono());
            txtCorreo.setText(contacto.getCorreo());
            listaContactos.getSelectionModel().select(contacto);

            lblMensaje.setText("Contacto encontrado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("El contacto no fue encontrado.");
        }
    }

    @FXML
    protected void eliminarContacto() {
        String nombre = txtNombre.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("Ingrese el nombre que desea eliminar.");
            return;
        }

        if (agenda.eliminar(nombre)) {
            actualizarLista();
            limpiarCampos();

            lblMensaje.setText("Contacto eliminado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("El contacto no existe.");
        }
    }

    private void actualizarLista() {
        listaContactos.getItems().setAll(agenda.getContactos());

        lblCantidad.setText(
                "Cantidad de contactos: " + agenda.getCantidad()
        );
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtNombre.requestFocus();
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class Contacto {

    private String nombre;
    private String telefono;
    private String correo;

    public Contacto(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    @Override
    public String toString() {
        return nombre + " | " + telefono + " | " + correo;
    }
}

class AgendaContactos {

    private final ArrayList<Contacto> contactos = new ArrayList<>();

    public boolean agregar(Contacto contacto) {
        if (buscar(contacto.getNombre()) != null) {
            return false;
        }

        contactos.add(contacto);
        return true;
    }

    public Contacto buscar(String nombre) {
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(nombre)) {
                return contacto;
            }
        }

        return null;
    }

    public boolean eliminar(String nombre) {
        Contacto contacto = buscar(nombre);

        if (contacto == null) {
            return false;
        }

        contactos.remove(contacto);
        return true;
    }

    public ArrayList<Contacto> getContactos() {
        return new ArrayList<>(contactos);
    }

    public int getCantidad() {
        return contactos.size();
    }
}