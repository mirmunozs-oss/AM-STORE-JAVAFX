package cl.duoc.modelo;

public class Figura extends ProductoAnime {
    private String escala;
    private boolean conCajaOriginal;

    public Figura() {
        super();
    }

    public Figura(String codigoProducto, String nombreProducto, int precioBase, String estado, Cliente cliente, String escala, boolean conCajaOriginal) {
        super(codigoProducto, nombreProducto, precioBase, estado, "FIGURA", cliente);
        this.escala = escala;
        this.conCajaOriginal = conCajaOriginal;
    }

    public String getEscala() { return escala; }
    public void setEscala(String escala) { this.escala = escala; }

    public boolean isConCajaOriginal() { return conCajaOriginal; }
    public void setConCajaOriginal(boolean conCajaOriginal) { this.conCajaOriginal = conCajaOriginal; }
}