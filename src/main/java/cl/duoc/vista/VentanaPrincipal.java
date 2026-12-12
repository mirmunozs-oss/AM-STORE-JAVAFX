package cl.duoc.vista;

import cl.duoc.controlador.TiendaController;
import cl.duoc.modelo.Cliente;
import cl.duoc.modelo.Figura;
import cl.duoc.modelo.Manga;
import cl.duoc.modelo.ProductoAnime;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class VentanaPrincipal {

    private final TiendaController controller = new TiendaController();
    private final ObservableList<ProductoAnime> listaProductos = FXCollections.observableArrayList();

    private TextField txtCodigo, txtNombre, txtPrecio, txtEditorial, txtEscala;
    private ComboBox<String> cmbTipo, cmbEstado;
    private ComboBox<Cliente> cmbCliente;
    private CheckBox chkEdicionEspecial, chkCajaOriginal;
    private HBox boxManga, boxFigura;
    private TableView<ProductoAnime> tabla;

    public void mostrar(Stage stage) {
        Label titulo = new Label("A&M Store - Gestión de Colección Anime");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #dee2e6; -fx-border-radius: 5;");

        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: AMS-1002");

        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre del manga o figura");

        txtPrecio = new TextField();
        txtPrecio.setPromptText("Ej: 15000");

        cmbEstado = new ComboBox<>(FXCollections.observableArrayList("Reservado", "En tienda", "Entregado"));
        cmbEstado.setValue("En tienda");

        cmbTipo = new ComboBox<>(FXCollections.observableArrayList("MANGA", "FIGURA"));
        cmbTipo.setValue("MANGA");

        cmbCliente = new ComboBox<>();
        cmbCliente.setPrefWidth(220);
        Button btnNuevoCliente = new Button("+ Cliente");
        btnNuevoCliente.setOnAction(e -> abrirDialogoCliente());
        HBox boxCliente = new HBox(8, cmbCliente, btnNuevoCliente);

        txtEditorial = new TextField();
        txtEditorial.setPromptText("Ej: Ivrea, Panini");
        chkEdicionEspecial = new CheckBox("Edición Especial");
        boxManga = new HBox(10, new Label("Editorial:"), txtEditorial, chkEdicionEspecial);
        boxManga.setAlignment(Pos.CENTER_LEFT);

        txtEscala = new TextField();
        txtEscala.setPromptText("Ej: 1/7, 1/8");
        chkCajaOriginal = new CheckBox("Con Caja Original");
        boxFigura = new HBox(10, new Label("Escala:"), txtEscala, chkCajaOriginal);
        boxFigura.setAlignment(Pos.CENTER_LEFT);
        boxFigura.setVisible(false);
        boxFigura.setManaged(false);

        cmbTipo.setOnAction(e -> actualizarCamposTipo());

        grid.add(new Label("Código:"), 0, 0);
        grid.add(txtCodigo, 1, 0);
        grid.add(new Label("Nombre:"), 2, 0);
        grid.add(txtNombre, 3, 0);

        grid.add(new Label("Precio Base ($):"), 0, 1);
        grid.add(txtPrecio, 1, 1);
        grid.add(new Label("Estado:"), 2, 1);
        grid.add(cmbEstado, 3, 1);

        grid.add(new Label("Tipo Producto:"), 0, 2);
        grid.add(cmbTipo, 1, 2);
        grid.add(new Label("Cliente:"), 2, 2);
        grid.add(boxCliente, 3, 2);

        grid.add(new Label("Detalle:"), 0, 3);
        grid.add(boxManga, 1, 3, 3, 1);
        grid.add(boxFigura, 1, 3, 3, 1);

        Button btnGuardar = new Button("Guardar Nuevo");
        btnGuardar.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
        btnGuardar.setOnAction(e -> guardarProducto());

        Button btnActualizar = new Button("Actualizar");
        btnActualizar.setStyle("-fx-background-color: #007bff; -fx-text-fill: white; -fx-font-weight: bold;");
        btnActualizar.setOnAction(e -> actualizarProducto());

        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white; -fx-font-weight: bold;");
        btnEliminar.setOnAction(e -> eliminarProducto());

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setOnAction(e -> limpiarFormulario());

        HBox botones = new HBox(12, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);
        botones.setAlignment(Pos.CENTER);

        tabla = new TableView<>(listaProductos);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<ProductoAnime, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoProducto"));

        TableColumn<ProductoAnime, String> colNombre = new TableColumn<>("Producto");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));

        TableColumn<ProductoAnime, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoProducto"));

        TableColumn<ProductoAnime, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioBase"));

        TableColumn<ProductoAnime, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn<ProductoAnime, String> colDetalle = new TableColumn<>("Detalle Específico");
        colDetalle.setCellValueFactory(cell -> {
            ProductoAnime p = cell.getValue();
            if (p instanceof Manga) {
                Manga m = (Manga) p;
                return new SimpleStringProperty("Ed: " + m.getEditorial() + (m.isEsEdicionEspecial() ? " (Especial)" : ""));
            } else if (p instanceof Figura) {
                Figura f = (Figura) p;
                return new SimpleStringProperty("Escala: " + f.getEscala() + (f.isConCajaOriginal() ? " (Con caja)" : " (Sin caja)"));
            }
            return new SimpleStringProperty("");
        });

        TableColumn<ProductoAnime, String> colCliente = new TableColumn<>("Cliente");
        colCliente.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCliente().toString()));

        tabla.getColumns().addAll(colCodigo, colNombre, colTipo, colPrecio, colEstado, colDetalle, colCliente);

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                cargarEnFormulario(newSel);
            }
        });

        VBox root = new VBox(15, titulo, grid, botones, tabla);
        root.setPadding(new Insets(20));

        cargarClientes();
        recargarTabla();

        Scene scene = new Scene(root, 950, 620);
        stage.setTitle("A&M Store - Sistema de Inventario y Reservas");
        stage.setScene(scene);
        stage.show();
    }

    private void actualizarCamposTipo() {
        boolean esManga = "MANGA".equals(cmbTipo.getValue());
        boxManga.setVisible(esManga);
        boxManga.setManaged(esManga);
        boxFigura.setVisible(!esManga);
        boxFigura.setManaged(!esManga);
    }

    private void cargarClientes() {
        cmbCliente.setItems(FXCollections.observableArrayList(controller.listarClientes()));
        if (!cmbCliente.getItems().isEmpty()) {
            cmbCliente.getSelectionModel().selectFirst();
        }
    }

    private void recargarTabla() {
        listaProductos.setAll(controller.listarProductos());
    }

    private ProductoAnime construirDesdeFormulario() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String precioStr = txtPrecio.getText().trim();
        Cliente cliente = cmbCliente.getValue();

        if (codigo.isEmpty() || nombre.isEmpty() || precioStr.isEmpty() || cliente == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos incompletos", "Completa Código, Nombre, Precio y Cliente.");
            return null;
        }

        int precio;
        try {
            precio = Integer.parseInt(precioStr);
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Precio inválido", "El precio debe ser un número entero.");
            return null;
        }

        String estado = cmbEstado.getValue();
        if ("MANGA".equals(cmbTipo.getValue())) {
            return new Manga(codigo, nombre, precio, estado, cliente, txtEditorial.getText().trim(), chkEdicionEspecial.isSelected());
        } else {
            return new Figura(codigo, nombre, precio, estado, cliente, txtEscala.getText().trim(), chkCajaOriginal.isSelected());
        }
    }

    private void guardarProducto() {
        ProductoAnime p = construirDesdeFormulario();
        if (p != null) {
            if (controller.guardarProducto(p)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Producto guardado en Oracle.");
                recargarTabla();
                limpiarFormulario();
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo guardar (revisa que el precio sea mayor a 0 y el código no esté repetido).");
            }
        }
    }

    private void actualizarProducto() {
        ProductoAnime p = construirDesdeFormulario();
        if (p != null) {
            if (controller.actualizarProducto(p)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Producto actualizado correctamente.");
                recargarTabla();
                limpiarFormulario();
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo actualizar el producto.");
            }
        }
    }

    private void eliminarProducto() {
        ProductoAnime seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un producto de la tabla para eliminar.");
            return;
        }
        if (controller.eliminarProducto(seleccionado.getCodigoProducto())) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Producto eliminado de Oracle.");
            recargarTabla();
            limpiarFormulario();
        }
    }

    private void cargarEnFormulario(ProductoAnime p) {
        txtCodigo.setText(p.getCodigoProducto());
        txtCodigo.setDisable(true);
        txtNombre.setText(p.getNombreProducto());
        txtPrecio.setText(String.valueOf(p.getPrecioBase()));
        cmbEstado.setValue(p.getEstado());
        cmbTipo.setValue(p.getTipoProducto());
        actualizarCamposTipo();

        for (Cliente c : cmbCliente.getItems()) {
            if (c.getRut().equals(p.getCliente().getRut())) {
                cmbCliente.setValue(c);
                break;
            }
        }

        if (p instanceof Manga) {
            Manga m = (Manga) p;
            txtEditorial.setText(m.getEditorial());
            chkEdicionEspecial.setSelected(m.isEsEdicionEspecial());
        } else if (p instanceof Figura) {
            Figura f = (Figura) p;
            txtEscala.setText(f.getEscala());
            chkCajaOriginal.setSelected(f.isConCajaOriginal());
        }
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtNombre.clear();
        txtPrecio.clear();
        txtEditorial.clear();
        txtEscala.clear();
        chkEdicionEspecial.setSelected(false);
        chkCajaOriginal.setSelected(false);
        cmbEstado.setValue("En tienda");
        tabla.getSelectionModel().clearSelection();
    }

    private void abrirDialogoCliente() {
        Dialog<Cliente> dialog = new Dialog<>();
        dialog.setTitle("Nuevo Cliente");
        dialog.setHeaderText("Registrar cliente en Oracle");

        ButtonType btnOk = new ButtonType("Guardar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnOk, ButtonType.CANCEL);

        GridPane g = new GridPane();
        g.setHgap(10);
        g.setVgap(10);
        TextField tRut = new TextField();
        tRut.setPromptText("Ej: 12345678-9");
        TextField tNom = new TextField();
        tNom.setPromptText("Nombre completo");
        TextField tTel = new TextField();
        tTel.setPromptText("Ej: 987654321");

        g.add(new Label("RUT:"), 0, 0);
        g.add(tRut, 1, 0);
        g.add(new Label("Nombre:"), 0, 1);
        g.add(tNom, 1, 1);
        g.add(new Label("Teléfono:"), 0, 2);
        g.add(tTel, 1, 2);
        dialog.getDialogPane().setContent(g);

        dialog.setResultConverter(btn -> {
            if (btn == btnOk) {
                return new Cliente(tRut.getText().trim(), tNom.getText().trim(), tTel.getText().trim());
            }
            return null;
        });

        dialog.showAndWait().ifPresent(nuevo -> {
            if (controller.guardarCliente(nuevo)) {
                cargarClientes();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente guardado", "Cliente agregado correctamente.");
            } else {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "Completa RUT, Nombre y Teléfono (y revisa que el RUT no exista).");
            }
        });
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}