package cl.duoc.modelo;

public abstract class ProductoAnime {
    private String codigoProducto;
    private String nombreProducto;
    private int precioBase;
    private String estado;
    private String tipoProducto;
    private Cliente cliente;

    public ProductoAnime() {
    }

    public ProductoAnime(String codigoProducto, String nombreProducto, int precioBase, String estado, String tipoProducto, Cliente cliente) {
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.precioBase = precioBase;
        this.estado = estado;
        this.tipoProducto = tipoProducto;
        this.cliente = cliente;
    }

    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public int getPrecioBase() { return precioBase; }
    public void setPrecioBase(int precioBase) { this.precioBase = precioBase; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTipoProducto() { return tipoProducto; }
    public void setTipoProducto(String tipoProducto) { this.tipoProducto = tipoProducto; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
}