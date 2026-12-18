package ni.edu.uam.ejercicio7;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtCantidad;

    @FXML
    private ListView<Producto> listaProductos;

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblMensaje;

    private final Inventario inventario = new Inventario();

    @FXML
    protected void agregarProducto() {
        try {
            String nombre = txtNombre.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());

            if (nombre.isEmpty()) {
                mostrarError("Ingrese el nombre del producto.");
                return;
            }

            if (precio < 0 || cantidad < 0) {
                mostrarError("El precio y la cantidad no pueden ser negativos.");
                return;
            }

            Producto producto = new Producto(nombre, precio, cantidad);

            if (inventario.agregar(producto)) {
                actualizarLista();
                limpiarCampos();

                lblMensaje.setText("Producto agregado.");
                lblMensaje.setStyle("-fx-text-fill: green;");
            } else {
                mostrarError("El producto ya existe.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese un precio y una cantidad válidos.");
        }
    }

    @FXML
    protected void buscarProducto() {
        String nombre = txtNombre.getText().trim();
        Producto producto = inventario.buscar(nombre);

        if (producto != null) {
            txtPrecio.setText(String.valueOf(producto.getPrecio()));
            txtCantidad.setText(String.valueOf(producto.getCantidad()));
            listaProductos.getSelectionModel().select(producto);

            lblMensaje.setText("Producto encontrado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("Producto no encontrado.");
        }
    }

    @FXML
    protected void modificarCantidad() {
        try {
            String nombre = txtNombre.getText().trim();
            int nuevaCantidad = Integer.parseInt(txtCantidad.getText());

            if (nuevaCantidad < 0) {
                mostrarError("La cantidad no puede ser negativa.");
                return;
            }

            if (inventario.modificarCantidad(nombre, nuevaCantidad)) {
                actualizarLista();

                lblMensaje.setText("Cantidad modificada.");
                lblMensaje.setStyle("-fx-text-fill: green;");
            } else {
                mostrarError("Producto no encontrado.");
            }

        } catch (NumberFormatException e) {
            mostrarError("Ingrese una cantidad válida.");
        }
    }

    @FXML
    protected void eliminarProducto() {
        String nombre = txtNombre.getText().trim();

        if (inventario.eliminar(nombre)) {
            actualizarLista();
            limpiarCampos();

            lblMensaje.setText("Producto eliminado.");
            lblMensaje.setStyle("-fx-text-fill: green;");
        } else {
            mostrarError("Producto no encontrado.");
        }
    }

    @FXML
    protected void calcularTotal() {
        lblTotal.setText(
                String.format(
                        "Valor total del inventario: C$ %.2f",
                        inventario.calcularValorTotal()
                )
        );
    }

    private void actualizarLista() {
        listaProductos.getItems().setAll(inventario.getProductos());
        calcularTotal();
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtPrecio.clear();
        txtCantidad.clear();
        txtNombre.requestFocus();
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.setStyle("-fx-text-fill: red;");
    }
}

class Producto {

    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double calcularValor() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Precio: C$ %.2f | Cantidad: %d | Valor: C$ %.2f",
                nombre,
                precio,
                cantidad,
                calcularValor()
        );
    }
}

class Inventario {

    private final ArrayList<Producto> productos = new ArrayList<>();

    public boolean agregar(Producto producto) {
        if (buscar(producto.getNombre()) != null) {
            return false;
        }

        productos.add(producto);
        return true;
    }

    public Producto buscar(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }

        return null;
    }

    public boolean modificarCantidad(String nombre, int nuevaCantidad) {
        Producto producto = buscar(nombre);

        if (producto == null) {
            return false;
        }

        producto.setCantidad(nuevaCantidad);
        return true;
    }

    public boolean eliminar(String nombre) {
        Producto producto = buscar(nombre);

        if (producto == null) {
            return false;
        }

        productos.remove(producto);
        return true;
    }

    public double calcularValorTotal() {
        double total = 0;

        for (Producto producto : productos) {
            total += producto.calcularValor();
        }

        return total;
    }

    public ArrayList<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
}