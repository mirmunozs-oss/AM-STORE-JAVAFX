package cl.duoc.dao;

import cl.duoc.modelo.ProductoAnime;
import java.util.List;

public interface IProductoDAO {
    boolean insertar(ProductoAnime producto);
    List<ProductoAnime> listarTodos();
    boolean actualizar(ProductoAnime producto);
    boolean eliminar(String codigoProducto);
}