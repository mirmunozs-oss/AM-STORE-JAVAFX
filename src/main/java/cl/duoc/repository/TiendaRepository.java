package cl.duoc.repository;

import cl.duoc.dao.ClienteDAOImpl;
import cl.duoc.dao.IClienteDAO;
import cl.duoc.dao.IProductoDAO;
import cl.duoc.dao.ProductoDAOImpl;
import cl.duoc.modelo.Cliente;
import cl.duoc.modelo.ProductoAnime;
import java.util.List;

public class TiendaRepository {

    private final IClienteDAO clienteDAO;
    private final IProductoDAO productoDAO;

    public TiendaRepository() {
        this.clienteDAO = new ClienteDAOImpl();
        this.productoDAO = new ProductoDAOImpl();
    }

    public List<Cliente> obtenerClientes() {
        return clienteDAO.listarTodos();
    }

    public boolean registrarCliente(Cliente cliente) {
        return clienteDAO.insertar(cliente);
    }

    public List<ProductoAnime> obtenerProductos() {
        return productoDAO.listarTodos();
    }

    public boolean registrarProducto(ProductoAnime producto) {
        return productoDAO.insertar(producto);
    }

    public boolean modificarProducto(ProductoAnime producto) {
        return productoDAO.actualizar(producto);
    }

    public boolean eliminarProducto(String codigoProducto) {
        return productoDAO.eliminar(codigoProducto);
    }
}
