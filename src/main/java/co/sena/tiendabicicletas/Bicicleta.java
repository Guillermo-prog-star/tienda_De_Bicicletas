package co.sena.tiendabicicletas;

public class Bicicleta {
    private String codigo; // único
    private String marca;
    private String modelo;
    private String tipo; // Montaña, Ruta, Urbana
    private double precio;
    private int inventario;

    public Bicicleta(String codigo, String marca, String modelo, String tipo, double precio, int inventario) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.precio = precio;
        this.inventario = inventario;
    }

    public String getCodigo() { return codigo; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }
    public int getInventario() { return inventario; }

    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setInventario(int inventario) { this.inventario = inventario; }

    @Override
    public String toString() {
        return String.format("Código=%s | Marca=%s | Modelo=%s | Tipo=%s | Precio=%.2f | Inv=%d",
                codigo, marca, modelo, tipo, precio, inventario);
    }
}