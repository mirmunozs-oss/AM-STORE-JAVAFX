package cl.duoc.dao;

import cl.duoc.conexion.ConexionDB;
import cl.duoc.modelo.Cliente;
import cl.duoc.modelo.Figura;
import cl.duoc.modelo.Manga;
import cl.duoc.modelo.ProductoAnime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    public boolean insertar(ProductoAnime p) {
        String sql = "INSERT INTO PRODUCTO_ANIME (codigo_producto, nombre_producto, precio_base, estado, "
                   + "tipo_producto, editorial, es_edicion_especial, escala, con_caja_original, rut_cliente) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getCodigoProducto());
            ps.setString(2, p.getNombreProducto());
            ps.setInt(3, p.getPrecioBase());
            ps.setString(4, p.getEstado());
            ps.setString(5, p.getTipoProducto());

            if (p instanceof Manga) {
                Manga m = (Manga) p;
                ps.setString(6, m.getEditorial());
                ps.setInt(7, m.isEsEdicionEspecial() ? 1 : 0);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.NUMERIC);
            } else if (p instanceof Figura) {
                Figura f = (Figura) p;
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.NUMERIC);
                ps.setString(8, f.getEscala());
                ps.setInt(9, f.isConCajaOriginal() ? 1 : 0);
            }

            ps.setString(10, p.getCliente().getRut());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
            return false;
        }
    }

    public List<ProductoAnime> listarTodos() {
        List<ProductoAnime> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre_completo, c.telefono "
                   + "FROM PRODUCTO_ANIME p "
                   + "JOIN CLIENTE c ON p.rut_cliente = c.rut "
                   + "ORDER BY p.codigo_producto";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getString("rut_cliente"),
                    rs.getString("nombre_completo"),
                    rs.getString("telefono")
                );

                String tipo = rs.getString("tipo_producto");
                ProductoAnime prod;

                if ("MANGA".equalsIgnoreCase(tipo)) {
                    prod = new Manga(
                        rs.getString("codigo_producto"),
                        rs.getString("nombre_producto"),
                        rs.getInt("precio_base"),
                        rs.getString("estado"),
                        c,
                        rs.getString("editorial"),
                        rs.getInt("es_edicion_especial") == 1
                    );
                } else {
                    prod = new Figura(
                        rs.getString("codigo_producto"),
                        rs.getString("nombre_producto"),
                        rs.getInt("precio_base"),
                        rs.getString("estado"),
                        c,
                        rs.getString("escala"),
                        rs.getInt("con_caja_original") == 1
                    );
                }
                lista.add(prod);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(ProductoAnime p) {
        String sql = "UPDATE PRODUCTO_ANIME SET nombre_producto = ?, precio_base = ?, estado = ?, "
                   + "tipo_producto = ?, editorial = ?, es_edicion_especial = ?, escala = ?, "
                   + "con_caja_original = ?, rut_cliente = ? WHERE codigo_producto = ?";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProducto());
            ps.setInt(2, p.getPrecioBase());
            ps.setString(3, p.getEstado());
            ps.setString(4, p.getTipoProducto());

            if (p instanceof Manga) {
                Manga m = (Manga) p;
                ps.setString(5, m.getEditorial());
                ps.setInt(6, m.isEsEdicionEspecial() ? 1 : 0);
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.NUMERIC);
            } else if (p instanceof Figura) {
                Figura f = (Figura) p;
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.NUMERIC);
                ps.setString(7, f.getEscala());
                ps.setInt(8, f.isConCajaOriginal() ? 1 : 0);
            }

            ps.setString(9, p.getCliente().getRut());
            ps.setString(10, p.getCodigoProducto());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String codigoProducto) {
        String sql = "DELETE FROM PRODUCTO_ANIME WHERE codigo_producto = ?";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigoProducto);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}
