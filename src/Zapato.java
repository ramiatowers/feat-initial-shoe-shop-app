public class Zapato {
    private final Categoria categoria;
    private final String marca;
    private final String modelo;
    private final int talla;
    private final double precio;

    public Zapato(Categoria categoria, String marca, String modelo, int talla, double precio) {
        this.categoria = categoria;
        this.marca = marca;
        this.modelo = modelo;
        this.talla = talla;
        this.precio = precio;
    }

    public Categoria getCategoria() {return categoria;}
    public String getMarca() {return marca;}
    public String getModelo() {return modelo;}
    public int getTalla() {return talla;}
    public double getPrecio() {return precio;}

    @Override
    public String toString() {
        return String.format("[%s] %s %s | talla %d | %.2f€",
                categoria, marca, modelo, talla, precio);
    }
}
