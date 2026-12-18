package ni.edu.uam.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

/**
 * Declaraciones de los componentes de la vista del mapa de sedes.
 * La lógica de dominio y de cálculo de rutas debe permanecer fuera del controlador.
 */
public class MapController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private TextField sourceNameField;

    @FXML
    private Button addSourceButton;

    @FXML
    private ComboBox<String> connectionOriginComboBox;

    @FXML
    private ComboBox<String> connectionDestinationComboBox;

    @FXML
    private Spinner<Integer> costSpinner;

    @FXML
    private Button addConnectionButton;

    @FXML
    private TableView<Object> connectionsTable;

    @FXML
    private TableColumn<Object, String> originColumn;

    @FXML
    private TableColumn<Object, String> destinationColumn;

    @FXML
    private TableColumn<Object, Integer> costColumn;

    @FXML
    private ComboBox<String> routeOriginComboBox;

    @FXML
    private ComboBox<String> routeDestinationComboBox;

    @FXML
    private Button calculateRouteButton;

    @FXML
    private Button importMapButton;

    @FXML
    private Button exportMapButton;

    @FXML
    private Label routeStatusLabel;

    @FXML
    private Label routeCostLabel;

    @FXML
    private Label routePathLabel;
}
