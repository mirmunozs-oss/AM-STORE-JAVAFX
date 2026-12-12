package cl.duoc.controlador;

import cl.duoc.modelo.Cliente;
import cl.duoc.modelo.ProductoAnime;
import cl.duoc.repository.TiendaRepository; 
import java.util.List;

public class TiendaController {

    private final TiendaRepository repository;

    public TiendaController() {
        this.repository = new TiendaRepository();
    }

    public List<Cliente> listarClientes() {
        return repository.obtenerClientes();
    }

    public boolean guardarCliente(Cliente cliente) {
        if (cliente == null || cliente.getRut().isEmpty() || cliente.getNombreCompleto().isEmpty() || cliente.getTelefono().isEmpty()) {
            return false;
        }
        return repository.registrarCliente(cliente);
    }

    public List<ProductoAnime> listarProductos() {
        return repository.obtenerProductos();
    }

    public boolean guardarProducto(ProductoAnime producto) {
        if (producto == null || producto.getPrecioBase() <= 0) {
            return false;
        }
        return repository.registrarProducto(producto);
    }

    public boolean actualizarProducto(ProductoAnime producto) {
        if (producto == null || producto.getPrecioBase() <= 0) {
            return false;
        }
        return repository.modificarProducto(producto);
    }

    public boolean eliminarProducto(String codigoProducto) {
        if (codigoProducto == null || codigoProducto.isEmpty()) {
            return false;
        }
        return repository.eliminarProducto(codigoProducto);
    }
}