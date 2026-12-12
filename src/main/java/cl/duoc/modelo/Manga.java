package cl.duoc.modelo;

public class Manga extends ProductoAnime {
    private String editorial;
    private boolean esEdicionEspecial;

    public Manga() {
        super();
    }

    public Manga(String codigoProducto, String nombreProducto, int precioBase, String estado, Cliente cliente, String editorial, boolean esEdicionEspecial) {
        super(codigoProducto, nombreProducto, precioBase, estado, "MANGA", cliente);
        this.editorial = editorial;
        this.esEdicionEspecial = esEdicionEspecial;
    }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public boolean isEsEdicionEspecial() { return esEdicionEspecial; }
    public void setEsEdicionEspecial(boolean esEdicionEspecial) { this.esEdicionEspecial = esEdicionEspecial; }
}