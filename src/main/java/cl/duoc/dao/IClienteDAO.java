package cl.duoc.dao;

import cl.duoc.modelo.Cliente;
import java.util.List;

public interface IClienteDAO {
    List<Cliente> listarTodos();
   boolean insertar(Cliente cliente);
}